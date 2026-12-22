package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.register.builder.block.ore.OreEntry;
import cn.erhio.erhiotech.common.block.ore.OreBlock;
import top.matcha.material_core.common.material.MiningLevels;

public class OreBlocks {
	/**
	 * 锡矿石
	 */
	public static final OreEntry TIN;

	static {
		TIN = EtApis.REGISTRATE.oreBlock("tin", OreBlock::new)
				.level(MiningLevels.STONE)
				.color(0xD8D8D8)
				.stone(1)
				.deepslate(2)
				.nether(3)
				.end(4)
				.lang("Tin")
				.register();
	}

	public static void init() {
	}
}