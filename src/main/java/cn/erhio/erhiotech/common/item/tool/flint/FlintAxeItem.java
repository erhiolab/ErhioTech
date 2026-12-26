package cn.erhio.erhiotech.common.item.tool.flint;

import cn.erhio.erhiotech.api.item.ICraftingDamageItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/**
 * @author Erhai_lake
 */
public class FlintAxeItem extends AxeItem implements ICraftingDamageItem {
	/**
	 * 创建可劈木板的燧石斧
	 *
	 * @param tier       工具等级
	 * @param properties 物品属性
	 */
	public FlintAxeItem(Tier tier, Properties properties) {
		super(tier, properties);
	}

	/**
	 * 判断合成后是否处理工具余物
	 *
	 * @param stack 工具
	 * @return 是否处理余物
	 */
	@Override
	public boolean hasCraftingRemainingItem(ItemStack stack) {
		return true;
	}

	@Override
	public ItemStack getCraftingRemainingItem(ItemStack stack) {
		return ICraftingDamageItem.super.craftingDamage(stack);
	}
}