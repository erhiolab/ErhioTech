package cn.erhio.erhiotech.common.multiblock.port;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.register.builder.port.PortKind;
import cn.howxu.mmcr.internal.port.ItemBusSize;
import cn.howxu.mmcr.internal.port.PortFamilyDescriptor;
import cn.howxu.mmcr.util.IOType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CokeOvenKind extends PortKind {
	/**
	 * 创建端口类型
	 *
	 * @param id            端口 id
	 * @param type        输入输出方向
	 * @param size          总线档位
	 * @param families      端口家族
	 * @param entityFactory 方块实体工厂
	 */
	public CokeOvenKind(String id, IOType type, @Nullable ItemBusSize size, List<PortFamilyDescriptor> families, BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory) {
		super(id, type, size, families, entityFactory);
	}

	@Override
	public List<ResourceLocation> overlayTextures() {
		return List.of(
				EtApis.loadMachine("coke_oven/bricks"),
				EtApis.loadMachine("coke_oven/bus")
		);
	}
}