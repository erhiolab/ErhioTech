package cn.erhio.erhiotech.common.item;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/**
 * @author Erhai_lake
 */
public class FlintAxeItem extends AxeItem {
    /**
     * 创建可劈木板的燧石斧
     * @param tier 工具等级
     * @param properties 物品属性
     */
    public FlintAxeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    /**
     * 判断合成后是否处理工具余物
     * @param stack 工具
     * @return 是否处理余物
     */
    @Override
    public boolean hasCraftingRemainingItem(ItemStack stack) {
        return true;
    }

    /**
     * 每次加工消耗一点耐久
     * @param stack 工具
     * @return 剩余工具, 损坏时返回空堆
     */
    @Override
    public ItemStack getCraftingRemainingItem(ItemStack stack) {
        ItemStack tool = stack.copyWithCount(1);
        tool.setDamageValue(tool.getDamageValue() + 1);
        return tool.getDamageValue() >= tool.getMaxDamage() ? ItemStack.EMPTY : tool;
    }
}
