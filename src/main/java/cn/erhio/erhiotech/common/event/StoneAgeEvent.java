package cn.erhio.erhiotech.common.event;

import cn.erhio.erhiotech.common.CampfireFuel;
import cn.erhio.erhiotech.common.EngineeringJournal;
import cn.erhio.erhiotech.common.register.EtItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * @author Erhai_lake
 */
public final class StoneAgeEvent {
    /**
     * 私有构造函数
     */
    private StoneAgeEvent() {
    }

    /**
     * 处理燧石打制, 点火与营火续燃
     * @param event 玩家右键方块事件
     */
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (player.isSpectator() || !player.mayBuild()) {
            return;
        }

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        ItemStack stack = event.getItemStack();
        BlockState state = level.getBlockState(pos);
        if (stack.is(Items.FLINT) && canKnap(state)) {
            if (!level.isClientSide) {
                stack.consume(1, player);
                int roll = level.random.nextInt(10);
                int flakes = roll < 7 ? 2 : roll < 9 ? 1 : 0;
                if (flakes > 0) {
                    give(player, new ItemStack(EtItems.FLINT_FLAKE.get(), flakes));
                    EngineeringJournal.record(player, EngineeringJournal.Entry.FLAKE);
                }
                if (flakes < 2) {
                    give(player, new ItemStack(EtItems.FLINT_CHIPS.get(), 2 - flakes));
                }
                level.playSound(null, pos, SoundEvents.STONE_HIT, SoundSource.BLOCKS, 1, 1.3F);
            }
        } else if (state.is(Blocks.TNT) && stack.is(EtItems.FIRE_DRILL.get())) {
            // 原版 TNT 按物品身份判断点火工具, 单独处理钻木取火器.
            if (!level.isClientSide) {
                Blocks.TNT.onCaughtFire(state, level, pos, event.getHitVec().getDirection(), player);
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 11);
                stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
                player.awardStat(Stats.ITEM_USED.get(EtItems.FIRE_DRILL.get()));
            }
        } else if (state.is(Blocks.CAMPFIRE) && !state.getValue(CampfireBlock.WATERLOGGED)
                && level.getBlockEntity(pos) instanceof CampfireBlockEntity fire) {
            int fuel = CampfireFuel.seconds(stack);
            if (fuel > 0) {
                if (!level.isClientSide && CampfireFuel.add(fire, fuel)) {
                    stack.consume(1, player);
                    level.playSound(null, pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 0.6F, 1);
                }
            } else if (!state.getValue(CampfireBlock.LIT) && (stack.is(EtItems.FIRE_DRILL.get()) || stack.is(Items.FLINT_AND_STEEL))) {
                if (!level.isClientSide && CampfireFuel.ignite(fire, player)) {
                    stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
                    level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 1, 1);
                    EngineeringJournal.record(player, EngineeringJournal.Entry.FIRE);
                }
            } else {
                return;
            }
        } else {
            return;
        }

        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        event.setCanceled(true);
    }

    /**
     * 判断岩石能否打制燧石
     * @param state 方块状态
     * @return 是否支持打制
     */
    private static boolean canKnap(BlockState state) {
        return state.is(Blocks.STONE) || state.is(Blocks.COBBLESTONE) || state.is(Blocks.ANDESITE)
                || state.is(Blocks.BASALT) || state.is(Blocks.GRANITE) || state.is(Blocks.DIORITE)
                || state.is(Blocks.DEEPSLATE);
    }

    /**
     * 交付产物, 背包已满时落在玩家脚下
     * @param player 玩家
     * @param stack 产物
     */
    private static void give(Player player, ItemStack stack) {
        if (!player.addItem(stack)) {
            player.drop(stack, false);
        }
    }
}
