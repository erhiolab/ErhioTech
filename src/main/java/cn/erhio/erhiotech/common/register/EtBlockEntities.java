package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.block.drying_rack.DryingRackBlockEntity;
import cn.erhio.erhiotech.common.block.drying_rack.DryingRackRenderer;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class EtBlockEntities {
	public static final BlockEntityEntry<DryingRackBlockEntity> DRYING_RACK;

	static {
		DRYING_RACK = EtApis.REGISTRATE.blockEntity("drying_rack", DryingRackBlockEntity::new)
				.renderer(() -> {
					return DryingRackRenderer::new;
				})
				.validBlock(FunctionalBlocks.DRYING_RACK)
				.register();
	}

	public static void init() {
	}
}