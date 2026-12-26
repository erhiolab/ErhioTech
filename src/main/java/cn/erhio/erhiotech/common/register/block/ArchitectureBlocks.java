package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.block.architecture.ArchitectureBlock;
import cn.erhio.erhiotech.api.register.builder.block.architecture.ArchitectureEntry;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.utils.block.MiningTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import top.matcha.material_core.common.material.MiningLevels;

public class ArchitectureBlocks {
	public static final ArchitectureEntry<ArchitectureBlock> COKE_OVEN_BRICKS;

	static {
		COKE_OVEN_BRICKS = EtApis.REGISTRATE.architecture("coke_oven_bricks", ArchitectureBlock::new)
				.wall()
				.slab()
				.stairs()
				.texture(EtApis.loadMachine("coke_oven/bricks"))
				.toolLevel(MiningLevels.WOOD)
				.toolType(MiningTypes.PICKAXE)
				.tab(EtCreativeTabs.ARCHITECTURES.getKey())
				.lang("Coke Oven Bricks")
				.properties((properties) -> {
					return BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)
							.sound(SoundType.DEEPSLATE_BRICKS);
				})
				.register();
	}

	public static void init() {
	}
}