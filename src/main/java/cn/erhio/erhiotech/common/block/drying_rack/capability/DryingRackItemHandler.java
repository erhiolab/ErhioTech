package cn.erhio.erhiotech.common.block.drying_rack.capability;

import cn.erhio.erhiotech.common.block.drying_rack.DryingRackBlockEntity;
import lombok.AllArgsConstructor;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;

@AllArgsConstructor
public class DryingRackItemHandler implements IItemHandler {
	private final DryingRackBlockEntity entity;

	// 只暴露当前层数对应的格位
	@Override
	public int getSlots() {
		return entity.slotCount();
	}

	// 读取格内物品
	@Override
	public ItemStack getStackInSlot(int slot) {
		if (slot < 0 || slot >= getSlots()) {
			return ItemStack.EMPTY;
		}
		return entity.getStack(slot);
	}

	// 仅接受有晾晒配方的物品, 每次一件
	@Override
	public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
		if (stack.isEmpty() || !entity.valid(slot, stack)) {
			return stack;
		}

		if (!simulate) {
			entity.insert(slot, stack);
		}
		return stack.copyWithCount(stack.getCount() - 1);
	}

	// 仅允许取出已晾干的物品
	@Override
	public ItemStack extractItem(int slot, int amount, boolean simulate) {
		if (amount <= 0 || slot < 0 || slot >= getSlots() || !entity.isFinished(slot)) {
			return ItemStack.EMPTY;
		}

		if (simulate) {
			return entity.getStack(slot).copy();
		}
		return entity.take(slot);
	}

	// 每格只放一件物品
	@Override
	public int getSlotLimit(int slot) {
		return 1;
	}

	// 物品需匹配格位的晾晒配方
	@Override
	public boolean isItemValid(int slot, ItemStack stack) {
		return entity.valid(slot, stack);
	}
}