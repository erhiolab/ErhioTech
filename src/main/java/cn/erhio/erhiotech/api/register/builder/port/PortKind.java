package cn.erhio.erhiotech.api.register.builder.port;

import cn.howxu.mmcr.MMCR;
import cn.howxu.mmcr.api.port.PortDefinition;
import cn.howxu.mmcr.internal.menu.ItemBusMenu;
import cn.howxu.mmcr.internal.port.IOPortKind;
import cn.howxu.mmcr.internal.port.ItemBusSize;
import cn.howxu.mmcr.internal.port.PortFamilyDescriptor;
import cn.howxu.mmcr.internal.tile.ItemBusBlockEntity;
import cn.howxu.mmcr.util.IOType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * 机器专用物品总线类型
 */
public class PortKind implements IOPortKind {
	/**
	 * 端口 id
	 */
	private final String id;

	/**
	 * 输入输出方向
	 */
	private final IOType type;

	/**
	 * 总线档位
	 */
	@Nullable
	private final ItemBusSize size;

	/**
	 * 端口家族
	 */
	private final List<PortFamilyDescriptor> families;

	/**
	 * 方块实体工厂
	 */
	private final BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory;

	/**
	 * 端口定义
	 */
	private final PortDefinition definition;

	/**
	 * 创建端口类型
	 *
	 * @param id            端口 id
	 * @param type        输入输出方向
	 * @param size   总线档位
	 * @param families      端口家族
	 * @param entityFactory 方块实体工厂
	 */
	public PortKind(
			String id,
			IOType type,
			@Nullable ItemBusSize size,
			List<PortFamilyDescriptor> families,
			BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory
	) {
		this.id = id;
		this.type = type;
		this.size = size;
		this.families = families;
		this.entityFactory = entityFactory;
		definition = PortDefinition.of(MMCR.id(id), List.of());
	}

	@Override
	public String id() {
		return id;
	}

	@Override
	public IOType ioType() {
		return type;
	}

	@Override
	public BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory() {
		return entityFactory;
	}

	@Override
	public PortDefinition definition() {
		return definition;
	}

	@Override
	public Optional<ItemBusSize> itemBusSize() {
		return Optional.ofNullable(size);
	}

	@Override
	public List<PortFamilyDescriptor> families() {
		return families;
	}

	@Override
	public AbstractContainerMenu createPortMenu(int containerId, Inventory inventory, Level level, BlockPos pos) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity instanceof ItemBusBlockEntity bus) {
			return new ItemBusMenu(containerId, inventory, bus);
		}
		return null;
	}
}