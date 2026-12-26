package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.common.register.block.ArchitectureBlocks;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import cn.erhio.erhiotech.common.register.block.OreBlocks;
import cn.erhio.erhiotech.common.register.block.SurfaceBlocks;

/**
 * @author Erhai_lake
 */
public class EtBlocks {
	public static void init() {
		OreBlocks.init();
		ArchitectureBlocks.init();
		SurfaceBlocks.init();
		FunctionalBlocks.init();
	}
}