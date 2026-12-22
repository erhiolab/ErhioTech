package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.block.drying_rack.DryingRackBlock;
import com.tterrag.registrate.util.entry.BlockEntry;

public class FunctionalBlocks {
	public static final BlockEntry<DryingRackBlock> DRYING_RACK;

	static {
		DRYING_RACK = EtApis.REGISTRATE.block("drying_rack", DryingRackBlock::new)
				.register();
	}

	public static void init() {
	}
}