package cn.erhio.erhiotech.common.multiblock.port;

import cn.howxu.mmcr.api.capability.CapabilitySnapshot;
import cn.howxu.mmcr.internal.block.IOPortBlock;
import cn.howxu.mmcr.internal.capability.ItemBusCapability;
import cn.howxu.mmcr.internal.port.IOPortKind;
import cn.howxu.mmcr.internal.tile.ItemBusBlockEntity;
import cn.howxu.mmcr.util.IOType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * 通用物品总线方块实体
 */
public class EtPortBlockEntity extends ItemBusBlockEntity {
	/**
	 * 端口类型
	 */
	private final IOPortKind kind;

	/**
	 * 能力快照
	 */
	@Nullable
	private CapabilitySnapshot capabilitySnapshot;

	/**
	 * 创建物品总线方块实体
	 *
	 * @param pos   方块坐标
	 * @param state 方块状态
	 */
	public EtPortBlockEntity(BlockPos pos, BlockState state) {
		this(pos, state, kindOf(state));
	}

	/**
	 * 创建物品总线方块实体
	 *
	 * @param pos   方块坐标
	 * @param state 方块状态
	 * @param kind  端口类型
	 */
	private EtPortBlockEntity(BlockPos pos, BlockState state, IOPortKind kind) {
		super(
				typeForKind(kind),
				pos,
				state,
				kind.itemBusSize().orElseThrow(() -> {
					return new IllegalStateException("Port is missing item bus size: " + kind.id());
				}).slots(),
				64L
		);
		this.kind = kind;
	}

	/**
	 * 从方块状态获取端口类型
	 *
	 * @param state 方块状态
	 * @return 端口类型
	 */
	private static IOPortKind kindOf(BlockState state) {
		if (state.getBlock() instanceof IOPortBlock port) {
			return port.kind();
		}
		throw new IllegalStateException("Block is not an IO port: " + state);
	}

	@Override
	public IOType ioType() {
		return kind.ioType();
	}

	@Override
	public IOPortKind kind() {
		return kind;
	}

	@Override
	public CapabilitySnapshot capabilitySnapshot() {
		if (capabilitySnapshot == null) {
			CapabilitySnapshot base = super.capabilitySnapshot();
			capabilitySnapshot = new CapabilitySnapshot(List.of(
					new ItemBusCapability(this, itemHandler(), IOType.INPUT),
					new ItemBusCapability(this, itemHandler(), IOType.OUTPUT)
			), base.additionalFacets());
		}
		return capabilitySnapshot;
	}
}