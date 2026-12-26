package cn.erhio.erhiotech.common.register.multiblock;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.register.builder.port.PortEntry;
import cn.erhio.erhiotech.common.multiblock.port.CokeOvenKind;
import cn.erhio.erhiotech.common.multiblock.port.EtPortBlockEntity;
import cn.howxu.mmcr.internal.port.ItemBusSize;
import cn.howxu.mmcr.util.IOType;

public class EtPorts {
	/**
	 * 焦炉总线
	 */
	public static final PortEntry COKE_OVEN_BUS;

	static {
		COKE_OVEN_BUS = EtApis.REGISTRATE.port("coke_oven_bus")
				.ioType(IOType.INPUT)
				.itemBus(ItemBusSize.TINY)
				.entityFactory(EtPortBlockEntity::new)
				.kindFactory(CokeOvenKind::new)
				.register();
	}

	public static void init() {
	}
}