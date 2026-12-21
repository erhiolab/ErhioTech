package cn.erhio.erhiotech.api.item;

import net.minecraft.world.item.ItemStack;

public interface ICraftingDamageItem {
	ItemStack getCraftingRemainingItem(ItemStack stack);

	/**
	 * 每次加工消耗一点耐久
	 *
	 * @param stack 工具
	 * @return 剩余工具, 损坏时返回空堆
	 */
	default ItemStack craftingDamage(ItemStack stack) {
		ItemStack tool = stack.copyWithCount(getCraftingDamage(stack));
		tool.setDamageValue(tool.getDamageValue() + getCraftingDamage(stack));
		return tool.getDamageValue() >= tool.getMaxDamage() ? ItemStack.EMPTY : tool;
	}

	default int getCraftingDamage(ItemStack stack) {
		return 1;
	}
}