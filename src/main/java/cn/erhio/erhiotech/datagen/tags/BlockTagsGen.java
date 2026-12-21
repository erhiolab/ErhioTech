package cn.erhio.erhiotech.datagen.tags;

import cn.erhio.erhiotech.tags.EtBlockTags;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

public class BlockTagsGen {
	public static void addBlockTags(RegistrateTagsProvider.IntrinsicImpl<Block> provider) {
		provider.addTag(EtBlockTags.INCORRECT_FOR_FLINT_TOOL)
				.addTag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
				.addTag(Tags.Blocks.ORES);
	}
}