package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.List;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class PlantDropsEvent {
	/**
	 * 徒手破坏树叶的木棍掉落概率
	 */
	private static final float STICK_CHANCE = 0.35F;

	/**
	 * 徒手破坏草丛的植物纤维掉落概率
	 */
	private static final float FIBER_CHANCE = 0.2F;


	/**
	 * 调整原木, 树叶和草丛的采集掉落
	 *
	 * @param event 方块掉落事件
	 */
	@SubscribeEvent
	public static void onBlockDrops(BlockDropsEvent event) {
		List<ItemEntity> drops = event.getDrops();
		BlockState state = event.getState();
		ItemStack tool = event.getTool();

		if (!(event.getBreaker() instanceof Player player) || player.isCreative() || player.isSpectator()) {
			return;
		}

		ServerLevel level = event.getLevel();
		if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) || level.restoringBlockSnapshots) {
			return;
		}

		if (state.is(BlockTags.LOGS) && !tool.canPerformAction(ItemAbilities.AXE_DIG)) {
			drops.clear();
			return;
		}

		if (tool.isEmpty() && state.is(BlockTags.LEAVES)) {
			// 替换原版木棍掉落, 避免两次独立判定抬高总概率.
			drops.removeIf((drop) -> {
				return drop.getItem().is(Items.STICK);
			});
			if (level.random.nextFloat() < STICK_CHANCE) {
				addDrop(event, new ItemStack(Items.STICK));
			}
		} else if (state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS)) {
			if (tool.isEmpty()) {
				if (level.random.nextFloat() < FIBER_CHANCE) {
					addDrop(event, EtItems.PLANT_FIBER.asStack());
				}
			} else if (EtTools.FLINT_KNIFE.isIn(tool)) {
				addDrop(event, EtItems.PLANT_FIBER.asStack(level.random.nextIntBetweenInclusive(2, 3)));
			}
		}
	}

	/**
	 * 将物品加入本次掉落列表
	 *
	 * @param event 方块掉落事件
	 * @param stack 掉落物品堆
	 */
	private static void addDrop(BlockDropsEvent event, ItemStack stack) {
		Vec3 pos = event.getPos().getCenter();
		ItemEntity drop = new ItemEntity(event.getLevel(), pos.x, pos.y, pos.z, stack);
		drop.setDefaultPickUpDelay();
		event.getDrops().add(drop);
	}
}