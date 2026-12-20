package cn.erhio.erhiotech.common.event;

import cn.erhio.erhiotech.common.register.EtItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

/**
 * @author Erhai_lake
 */
public final class PlantDropsEvent {
    /**
     * 徒手破坏树叶的木棍掉落概率
     */
    private static final float STICK_CHANCE = 0.35F;

    /**
     * 徒手破坏草丛的植物纤维掉落概率
     */
    private static final float FIBER_CHANCE = 0.2F;

    /**
     * 私有构造函数
     */
    private PlantDropsEvent() {
    }

    /**
     * 调整原木, 树叶和草丛的采集掉落
     *
     * @param event 方块掉落事件
     */
    public static void onBlockDrops(BlockDropsEvent event) {
        if (!(event.getBreaker() instanceof Player player) || player.isCreative() || player.isSpectator()) {
            return;
        }

        var level = event.getLevel();
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) || level.restoringBlockSnapshots) {
            return;
        }

        var state = event.getState();
        ItemStack tool = event.getTool();
        if (state.is(BlockTags.LOGS) && !tool.canPerformAction(ItemAbilities.AXE_DIG)) {
            event.getDrops().clear();
            return;
        }

        if (tool.isEmpty() && state.is(BlockTags.LEAVES)) {
            // 替换原版木棍掉落, 避免两次独立判定抬高总概率.
            event.getDrops().removeIf(drop -> drop.getItem().is(Items.STICK));
            if (level.random.nextFloat() < STICK_CHANCE) {
                addDrop(event, new ItemStack(Items.STICK));
            }
        } else if (state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS)) {
            if (tool.isEmpty()) {
                if (level.random.nextFloat() < FIBER_CHANCE) {
                    addDrop(event, new ItemStack(EtItems.PLANT_FIBER.get()));
                }
            } else if (tool.is(EtItems.FLINT_KNIFE.get())) {
                addDrop(event, new ItemStack(EtItems.PLANT_FIBER.get(), level.random.nextIntBetweenInclusive(2, 3)));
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
        var pos = event.getPos().getCenter();
        ItemEntity drop = new ItemEntity(event.getLevel(), pos.x, pos.y, pos.z, stack);
        drop.setDefaultPickUpDelay();
        event.getDrops().add(drop);
    }
}
