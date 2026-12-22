package cn.erhio.erhiotech.common.gameplay;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.event.StoneAgeEvent;
import cn.erhio.erhiotech.network.KnappingPayload;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.BitSet;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class KnappingSession {
	private static final Map<ServerPlayer, KnappingSession> ACTIVE = new WeakHashMap<>();

	private final int id;
	private final BlockPos pos;
	private final ResourceKey<Level> dimension;
	private final Block support;
	private RecipeHolder<KnappingRecipe> holder;
	private KnappingCatalyst catalyst;
	private BitSet mask;
	private int mistakes;

	// 绑定玩家开始打制时使用的岩面
	private KnappingSession(ServerPlayer player, BlockPos pos) {
		id = player.getRandom().nextInt();
		this.pos = pos.immutable();
		dimension = player.level().dimension();
		support = player.level().getBlockState(pos).getBlock();
	}

	// 开启预览, 此时不扣材料
	public static void open(ServerPlayer player, BlockPos pos) {
		KnappingSession session = new KnappingSession(player, pos);
		ACTIVE.put(player, session);
		session.send(player, KnappingPayload.OPEN);
	}

	// 玩家离线时丢弃未完成的石坯
	@SubscribeEvent
	public static void logout(PlayerEvent.PlayerLoggedOutEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			ACTIVE.remove(player);
		}
	}

	// 离开岩面或失去操作资格时关闭界面
	@SubscribeEvent
	public static void tick(PlayerTickEvent.Post event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			KnappingSession session = ACTIVE.get(player);
			if (session != null && !session.valid(player)) {
				session.finish(player, KnappingPayload.CLOSE);
			}
		}
	}

	// 检查岩面是否仍然可达
	private boolean valid(ServerPlayer player) {
		return player.isAlive() && !player.isSpectator() && player.mayBuild()
				&& player.level().dimension() == dimension && player.canInteractWithBlock(pos, 0.0)
				&& player.level().getBlockState(pos).is(support);
	}

	// 拒绝过期会话, 越界落点和锁定后换图
	public static void handle(ServerPlayer player, int id, int action, String name) {
		KnappingSession session = ACTIVE.get(player);
		if (session == null || session.id != id) {
			return;
		}
		if (action == KnappingPayload.CLOSE || !session.valid(player)) {
			session.finish(player, KnappingPayload.CLOSE);
			return;
		}
		if (session.holder != null) {
			if (session.holder.id().toString().equals(name)) {
				session.strike(player, session.holder, action);
			}
			return;
		}
		ResourceLocation key = ResourceLocation.tryParse(name);
		if (key == null) {
			return;
		}
		RecipeHolder<KnappingRecipe> target = KnappingRecipe.find(player.level(), key);
		if (target != null) {
			session.strike(player, target, action);
		}
	}

	// 按顺序取首个库存足够的用料
	private SizedIngredient pick(ServerPlayer player, KnappingRecipe recipe) {
		for (SizedIngredient material : recipe.getMaterials()) {
			if (total(player, material) >= material.count()) {
				return material;
			}
		}
		return null;
	}

	// 统计背包内匹配该用料的物品数
	private int total(ServerPlayer player, SizedIngredient material) {
		int total = 0;
		for (ItemStack stack : player.getInventory().items) {
			if (material.ingredient().test(stack)) {
				total += stack.getCount();
			}
		}
		return total;
	}

	// 扣除用料要求的数量
	private void consume(ServerPlayer player, SizedIngredient material) {
		int left = material.count();
		for (ItemStack stack : player.getInventory().items) {
			if (left == 0) {
				break;
			}
			if (material.ingredient().test(stack)) {
				int amount = Math.min(left, stack.getCount());
				stack.shrink(amount);
				left -= amount;
			}
		}
	}

	// 先扣一份足够的用料, 再消耗催化剂
	private boolean pay(ServerPlayer player, KnappingRecipe recipe, KnappingCatalyst matched) {
		ItemStack tool = player.getMainHandItem();
		if (!matched.test(tool)) {
			return false;
		}
		if (player.isCreative()) {
			return true;
		}
		SizedIngredient material = pick(player, recipe);
		if (material == null) {
			return false;
		}
		consume(player, material);
		if (tool.isDamageableItem()) {
			tool.hurtAndBreak(matched.getCount(), player, EquipmentSlot.MAINHAND);
		} else {
			tool.shrink(matched.getCount());
		}
		player.getInventory().setChanged();
		return true;
	}

	// 首击锁定配方与催化剂, 此后只处理石坯
	private void strike(ServerPlayer player, RecipeHolder<KnappingRecipe> target, int index) {
		KnappingRecipe recipe = target.value();
		BitSet current = mask == null ? recipe.createMask() : mask;
		if (index < 0 || index >= recipe.getWidth() * recipe.getHeight() || !recipe.exposed(current, index)) {
			return;
		}
		if (holder == null) {
			KnappingCatalyst matched = recipe.getCatalyst(player.getMainHandItem());
			if (matched == null || !pay(player, recipe, matched)) {
				send(player, KnappingPayload.SHORTAGE);
				return;
			}
			holder = target;
			catalyst = matched;
			mask = recipe.createMask();
		}
		player.serverLevel().sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, player.level().getBlockState(pos)),
				pos.getX() + 0.5, pos.getY() + 1.05, pos.getZ() + 0.5, 4, 0.15, 0.02, 0.15, 0.04);
		if (recipe.getOutline().get(index)) {
			player.level().playSound(null, pos, SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 0.7F, 0.8F);
			if (mistakes < catalyst.getTolerance()) {
				mistakes++;
				send(player, KnappingPayload.CRACK);
			} else {
				finish(player, KnappingPayload.BROKEN);
			}
			return;
		}
		mask.clear(index);
		player.level().playSound(null, pos, SoundEvents.STONE_HIT, SoundSource.BLOCKS, 0.6F, 1.2F);
		if (recipe.remaining(mask) == 0) {
			finish(player, KnappingPayload.DONE);
			StoneAgeEvent.give(player, recipe.getResult().copy());
			EngineeringJournal.record(player, EngineeringJournal.Entry.KNAPPING);
		} else {
			send(player, index);
		}
	}

	// 先移除会话再通知客户端, 防止重复结算
	private void finish(ServerPlayer player, int action) {
		ACTIVE.remove(player);
		send(player, action);
	}

	// 同步当前石坯
	private void send(ServerPlayer player, int action) {
		String name = holder == null ? "" : holder.id().toString();
		BitSet state = mask == null ? new BitSet() : BitSet.valueOf(mask.toLongArray());

		PacketDistributor.sendToPlayer(player, new KnappingPayload(id, action, name, state, mistakes));
	}
}