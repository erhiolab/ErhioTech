package cn.erhio.erhiotech.common.block.drying_rack;

import cn.erhio.erhiotech.api.block.entity.BasicBlockEntity;
import cn.erhio.erhiotech.api.block.entity.ITickableBlockEntity;
import cn.erhio.erhiotech.common.block.drying_rack.capability.DryingRackItemHandler;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class DryingRackBlockEntity extends BasicBlockEntity implements ITickableBlockEntity<DryingRackBlockEntity> {
	/**
	 * 单层可晾晒的格数
	 */
	public static final int LAYER_SLOTS = 4;

	/**
	 * 双层摆满时的总格数
	 */
	public static final int SLOTS = LAYER_SLOTS * 2;

	/**
	 * 晾晒中同步进度的间隔刻数
	 */
	private static final int SYNC_INTERVAL = 20;

	// 每格的物品与晾晒进度
	private final NonNullList<ItemStack> items = NonNullList.withSize(SLOTS, ItemStack.EMPTY);
	private final int[] progress = new int[SLOTS];
	private final int[] time = new int[SLOTS];
	// 距上次同步给客户端的刻数
	private int syncTicks;
	// 供能力查询使用的物品处理器
	@Getter
	private final DryingRackItemHandler itemHandler = new DryingRackItemHandler(this);

	/**
	 * 创建晾晒架方块实体.
	 *
	 * @param type  方块实体类型
	 * @param pos   方块位置
	 * @param state 方块状态
	 */
	public DryingRackBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	// 当前层数开放的格数
	public int slotCount() {
		return getBlockState().getValue(DryingRackBlock.LAYERS) * LAYER_SLOTS;
	}

	// 读取格内物品
	public ItemStack getStack(int slot) {
		return items.get(slot);
	}

	// 格子为空且物品有晾晒配方
	public boolean valid(int slot, ItemStack stack) {
		if (slot < 0 || slot >= slotCount() || !items.get(slot).isEmpty() || level == null) {
			return false;
		}
		return DryingRecipe.find(level, stack) != null;
	}

	// 已放入物品且已晾晒完成
	public boolean isFinished(int slot) {
		return !items.get(slot).isEmpty() && progress[slot] >= time[slot];
	}

	// 剩余晾晒刻数
	public int remaining(int slot) {
		if (items.get(slot).isEmpty()) {
			return 0;
		}
		return Math.max(0, time[slot] - progress[slot]);
	}

	// 从最后放入的一格往前找
	public int lastSlot() {
		for (int slot = SLOTS - 1; slot >= 0; slot--) {
			if (!items.get(slot).isEmpty()) {
				return slot;
			}
		}
		return -1;
	}

	// 从最后放入的一格往前找已完成的
	public int lastFinished() {
		for (int slot = SLOTS - 1; slot >= 0; slot--) {
			if (isFinished(slot)) {
				return slot;
			}
		}
		return -1;
	}

	// 从指定层的第一格往后找一个空位
	public int emptySlot(int base) {
		for (int slot = base; slot < base + LAYER_SLOTS; slot++) {
			if (items.get(slot).isEmpty()) {
				return slot;
			}
		}
		return -1;
	}

	// 放入一件物品并记录晾晒时长
	public boolean insert(int slot, ItemStack stack) {
		if (level == null || slot < 0 || slot >= SLOTS || !items.get(slot).isEmpty()) {
			return false;
		}
		RecipeHolder<DryingRecipe> holder = DryingRecipe.find(level, stack);

		if (holder == null) {
			return false;
		}
		DryingRecipe recipe = holder.value();
		items.set(slot, stack.copyWithCount(1));
		progress[slot] = 0;
		time[slot] = recipe.getTime();

		if (time[slot] <= 0) {
			items.set(slot, recipe.getResult().copy());
		}
		markDirtyAndUpdate();
		return true;
	}

	// 取出指定格并清空进度
	public ItemStack take(int slot) {
		ItemStack stack = items.get(slot);
		if (stack.isEmpty()) {
			return ItemStack.EMPTY;
		}
		items.set(slot, ItemStack.EMPTY);
		progress[slot] = 0;
		time[slot] = 0;
		markDirtyAndUpdate();
		return stack;
	}

	// 破坏时掉出内部全部物品
	public void dropItems(Level level, BlockPos pos) {
		boolean changed = false;

		for (int slot = 0; slot < SLOTS; slot++) {
			ItemStack stack = items.get(slot);
			if (stack.isEmpty()) {
				continue;
			}
			Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, stack);
			items.set(slot, ItemStack.EMPTY);
			progress[slot] = 0;
			time[slot] = 0;
			changed = true;
		}

		if (changed) {
			markDirty();
		}
	}

	// 晾晒条件, 暂时无条件直接允许
	public static boolean canDrying(Level level, BlockPos pos, BlockState state) {
		return !state.getValue(DryingRackBlock.WATERLOGGED);
	}

	// 每刻推进各格的晾晒进度
	@Override
	public void serverTick(Level level, BlockPos pos, BlockState state, DryingRackBlockEntity entity) {
		if (!canDrying(level, pos, state)) {
			return;
		}
		boolean changed = false;
		boolean finished = false;

		for (int slot = 0; slot < SLOTS; slot++) {
			if (items.get(slot).isEmpty() || progress[slot] >= time[slot]) {
				continue;
			}
			progress[slot]++;
			changed = true;

			if (progress[slot] < time[slot]) {
				continue;
			}
			RecipeHolder<DryingRecipe> holder = DryingRecipe.find(level, items.get(slot));

			if (holder == null) {
				continue;
			}
			items.set(slot, holder.value().getResult().copy());
			finished = true;
		}

		if (finished) {
			syncTicks = 0;
			markDirtyAndUpdate();
		} else if (!changed) {
			syncTicks = 0;
		} else if (++syncTicks >= SYNC_INTERVAL) {
			syncTicks = 0;
			markDirtyAndUpdate();
		} else {
			markDirty();
		}
	}

	// 存档与同步都保存每格物品及进度
	@Override
	protected void write(CompoundTag tag) {
		HolderLookup.Provider provider = provider();

		if (provider == null) {
			return;
		}
		ListTag list = new ListTag();

		for (int slot = 0; slot < SLOTS; slot++) {
			if (items.get(slot).isEmpty()) {
				continue;
			}
			CompoundTag data = new CompoundTag();
			data.putInt("slot", slot);
			data.put("item", items.get(slot).save(provider));
			data.putInt("progress", progress[slot]);
			data.putInt("time", time[slot]);
			list.add(data);
		}
		tag.put("drying", list);
	}

	// 读档与同步都还原每格物品及进度
	@Override
	protected void read(CompoundTag tag) {
		for (int slot = 0; slot < SLOTS; slot++) {
			items.set(slot, ItemStack.EMPTY);
			progress[slot] = 0;
			time[slot] = 0;
		}
		HolderLookup.Provider provider = provider();

		if (provider == null) {
			return;
		}
		ListTag list = tag.getList("drying", Tag.TAG_COMPOUND);

		for (int index = 0; index < list.size(); index++) {
			CompoundTag data = list.getCompound(index);
			int slot = data.getInt("slot");

			if (slot < 0 || slot >= SLOTS) {
				continue;
			}
			items.set(slot, ItemStack.parseOptional(provider, data.getCompound("item")));
			progress[slot] = data.getInt("progress");
			time[slot] = data.getInt("time");
		}
	}

	// 读写物品需要的注册表入口
	private HolderLookup.Provider provider() {
		return level == null ? null : level.registryAccess();
	}
}