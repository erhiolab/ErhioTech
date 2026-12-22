package cn.erhio.erhiotech.common.gameplay;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.event.StoneAgeEvent;
import cn.erhio.erhiotech.network.KnappingPayload;
import cn.erhio.erhiotech.tags.EtItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class KnappingSession {
	private static final Map<ServerPlayer, KnappingSession> ACTIVE = new WeakHashMap<>();
	private static final KnappingPattern[] PATTERNS = KnappingPattern.values();

	private final int id;
	private final BlockPos pos;
	private final ResourceKey<Level> dimension;
	private final Block support;
	private final boolean hammer;
	private KnappingPattern pattern;
	private long mask = KnappingPattern.BLANK;
	private boolean cracked;

	// 绑定玩家开始打制时使用的岩面和工具
	private KnappingSession(ServerPlayer player, BlockPos pos) {
		id = player.getRandom().nextInt();
		this.pos = pos.immutable();
		dimension = player.level().dimension();
		support = player.level().getBlockState(pos).getBlock();
		hammer = EtTools.STONE_HAMMER.isIn(player.getMainHandItem());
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

	// 拒绝过期会话, 越界落点和中途换图
	public static void handle(ServerPlayer player, int id, int action) {
		KnappingSession session = ACTIVE.get(player);
		if (session == null || session.id != id) {
			return;
		}
		if (action == KnappingPayload.CLOSE || !session.valid(player)) {
			session.finish(player, KnappingPayload.CLOSE);
			return;
		}
		if (action < 0 || action >= PATTERNS.length * KnappingPattern.CELLS) {
			return;
		}
		KnappingPattern target = PATTERNS[action / KnappingPattern.CELLS];
		int index = action % KnappingPattern.CELLS;
		if ((session.pattern == null || session.pattern == target) && KnappingPattern.exposed(session.mask, index)) {
			session.strike(player, target, index);
		}
	}

	// 先清点再扣料, 六种石块允许混用
	private boolean pay(ServerPlayer player, int cost) {
		ItemStack tool = player.getMainHandItem();
		if (hammer ? !EtTools.STONE_HAMMER.isIn(tool) : !EtItems.FLINT_FLAKE.isIn(tool)) {
			return false;
		}
		if (player.isCreative()) {
			return true;
		}
		int total = 0;
		for (ItemStack stack : player.getInventory().items) {
			if (stack.is(EtItemTags.STONE_PIECES)) {
				total += stack.getCount();
			}
		}
		if (total < cost) {
			return false;
		}
		for (ItemStack stack : player.getInventory().items) {
			if (stack.is(EtItemTags.STONE_PIECES)) {
				int amount = Math.min(cost, stack.getCount());
				stack.shrink(amount);
				cost -= amount;
				if (cost == 0) {
					break;
				}
			}
		}
		if (hammer) {
			tool.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
		} else {
			tool.shrink(1);
		}
		player.getInventory().setChanged();
		return true;
	}

	// 首击锁定工具与图样, 此后只处理石坯
	private void strike(ServerPlayer player, KnappingPattern target, int index) {
		if (pattern == null) {
			if (!pay(player, target.getCost())) {
				send(player, KnappingPayload.SHORTAGE);
				return;
			}
			pattern = target;
		}
		player.serverLevel().sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, player.level().getBlockState(pos)),
				pos.getX() + 0.5, pos.getY() + 1.05, pos.getZ() + 0.5, 4, 0.15, 0.02, 0.15, 0.04);
		long bit = 1L << index;
		if ((target.getOutline() & bit) != 0) {
			player.level().playSound(null, pos, SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 0.7F, 0.8F);
			if (hammer && !cracked) {
				cracked = true;
				send(player, KnappingPayload.CRACK);
			} else {
				finish(player, KnappingPayload.BROKEN);
			}
			return;
		}
		mask &= ~bit;
		player.level().playSound(null, pos, SoundEvents.STONE_HIT, SoundSource.BLOCKS, 0.6F, 1.2F);
		if (mask == target.getOutline()) {
			finish(player, KnappingPayload.DONE);
			StoneAgeEvent.give(player, target.getOutput().asStack());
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
		PacketDistributor.sendToPlayer(player, new KnappingPayload(id, action, mask));
	}
}