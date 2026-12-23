package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.common.block.drying_rack.DryingRackBlock;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.utils.block.MiningTypes;
import com.tterrag.registrate.util.entry.BlockEntry;

public class FunctionalBlocks {
	public static final BlockEntry<DryingRackBlock> DRYING_RACK;

	static {
		DRYING_RACK = EtApis.REGISTRATE.block("drying_rack", DryingRackBlock::new)
				.blockstate(DryingRackBlock.genBlockState())
				.loot(DryingRackBlock.genLoot())
				.item()
				.tab(EtCreativeTabs.FUNCTIONAL.getKey())
				.model(ItemModelGen.withModel("block/drying_rack/simple"))
				.build()
				.tag(MiningTypes.AXE.tag())
				.lang("Drying Rack")
				.register();
	}

	public static void init() {
	}
}