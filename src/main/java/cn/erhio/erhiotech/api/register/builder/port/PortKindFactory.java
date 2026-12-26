package cn.erhio.erhiotech.api.register.builder.port;

import cn.howxu.mmcr.internal.port.ItemBusSize;
import cn.howxu.mmcr.internal.port.PortFamilyDescriptor;
import cn.howxu.mmcr.util.IOType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * 端口类型工厂
 */
@FunctionalInterface
public interface PortKindFactory {
	/**
	 * 创建端口类型
	 *
	 * @param id            端口 id
	 * @param ioType        输入输出方向
	 * @param itemBusSize   总线档位
	 * @param families      端口家族
	 * @param entityFactory 方块实体工厂
	 * @return 端口类型
	 */
	PortKind create(
			String id,
			IOType ioType,
			@Nullable ItemBusSize itemBusSize,
			List<PortFamilyDescriptor> families,
			BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory
	);
}