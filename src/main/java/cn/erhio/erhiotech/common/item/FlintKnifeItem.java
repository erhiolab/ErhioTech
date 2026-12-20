package cn.erhio.erhiotech.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;

/**
 * @author Erhai_lake
 */
public final class FlintKnifeItem extends FlintAxeItem {
    /**
     * 创建可割草, 剥皮和切肉的小刀
     * @param tier 工具等级
     * @param properties 物品属性
     */
    public FlintKnifeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    /**
     * 小刀只支持剥皮动作
     * @param stack 小刀
     * @param ability 工具动作
     * @return 是否允许执行
     */
    @Override
    public boolean canPerformAction(ItemStack stack, ItemAbility ability) {
        return ability == ItemAbilities.AXE_STRIP;
    }

    /**
     * 限制剥皮目标
     * @param context 使用上下文
     * @return 交互结果
     */
    @Override
    public InteractionResult useOn(UseOnContext context) {
        return context.getLevel().getBlockState(context.getClickedPos()).is(BlockTags.LOGS)
                ? super.useOn(context) : InteractionResult.PASS;
    }

    /**
     * 草丛硬度为零, 需要单独扣除耐久
     * @param stack 小刀
     * @param level 世界
     * @param state 方块状态
     * @param pos 方块坐标
     * @param entity 使用者
     * @return 是否使用了小刀
     */
    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
        if (state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS)) {
            if (!level.isClientSide) {
                stack.hurtAndBreak(1, entity, EquipmentSlot.MAINHAND);
            }
            return true;
        }
        return super.mineBlock(stack, level, state, pos, entity);
    }
}
