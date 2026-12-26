package cn.erhio.erhiotech.api.register.builder.port;

import cn.howxu.mmcr.internal.port.ItemBusSize;
import cn.howxu.mmcr.internal.port.PortFamilyDescriptor;
import cn.howxu.mmcr.registry.PortKinds;
import cn.howxu.mmcr.util.IOType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * 输入输出总线构建器
 */
public class PortBuilder {
	/**
	 * 端口 id
	 */
	private final String id;

	/**
	 * 输入输出方向
	 */
	@Nullable
	private IOType ioType;

	/**
	 * 总线档位
	 */
	@Nullable
	private ItemBusSize itemBusSize;

	/**
	 * 端口家族
	 */
	private final List<PortFamilyDescriptor> families = new ArrayList<>();

	/**
	 * 方块实体工厂
	 */
	@Nullable
	private BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory;

	/**
	 * 端口类型工厂
	 */
	private PortKindFactory kindFactory = PortKind::new;

	/**
	 * 创建输入输出总线构建器
	 *
	 * @param name 端口名称
	 */
	public PortBuilder(String name) {
		id = name;
	}

	/**
	 * 设置输入输出方向
	 *
	 * @param ioType 输入输出方向
	 * @return 当前构建器
	 */
	public PortBuilder ioType(IOType ioType) {
		this.ioType = ioType;
		return this;
	}

	/**
	 * 设置物品总线档位
	 *
	 * @param itemBusSize 总线档位
	 * @return 当前构建器
	 */
	public PortBuilder itemBus(ItemBusSize itemBusSize) {
		this.itemBusSize = itemBusSize;
		return this;
	}

	/**
	 * 添加端口家族
	 *
	 * @param family 端口家族
	 * @return 当前构建器
	 */
	public PortBuilder family(PortFamilyDescriptor family) {
		families.add(family);
		return this;
	}

	/**
	 * 添加多个端口家族
	 *
	 * @param families 端口家族
	 * @return 当前构建器
	 */
	public PortBuilder families(Collection<PortFamilyDescriptor> families) {
		this.families.addAll(families);
		return this;
	}

	/**
	 * 设置方块实体工厂
	 *
	 * @param entityFactory 方块实体工厂
	 * @return 当前构建器
	 */
	public PortBuilder entityFactory(BlockEntityType.BlockEntitySupplier<? extends BlockEntity> entityFactory) {
		this.entityFactory = entityFactory;
		return this;
	}

	/**
	 * 设置端口类型工厂
	 *
	 * @param kindFactory 端口类型工厂
	 * @return 当前构建器
	 */
	public PortBuilder kindFactory(PortKindFactory kindFactory) {
		this.kindFactory = Objects.requireNonNull(kindFactory, "Port kind factory is null: " + id);
		return this;
	}

	/**
	 * 完成注册
	 *
	 * @return 端口注册项
	 */
	public PortEntry register() {
		Objects.requireNonNull(ioType, "Port is missing io type: " + id);
		Objects.requireNonNull(entityFactory, "Port is missing entity factory: " + id);
		PortKind kind = kindFactory.create(id, ioType, itemBusSize, List.copyOf(families), entityFactory);
		PortKinds.register(kind);
		PortEntry entry = new PortEntry(kind);
		PortEntry.add(entry);
		return entry;
	}
}