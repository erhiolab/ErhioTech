package cn.erhio.erhiotech.common.block.drying_rack;

import cn.erhio.erhiotech.api.block.BasicBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class DryingRackBlockEntity extends BasicBlockEntity {
	/**
	 * 创建基础 BlockEntity.
	 *
	 * @param type  BlockEntity 类型
	 * @param pos   方块位置
	 * @param state 方块状态
	 */
	public DryingRackBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}
}