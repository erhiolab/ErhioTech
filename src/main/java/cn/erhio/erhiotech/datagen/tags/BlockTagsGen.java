package cn.erhio.erhiotech.datagen.tags;

import cn.erhio.erhiotech.tags.EtBlockTags;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

/**
 * 方块标签生成器
 */
public class BlockTagsGen {
	/**
	 * 添加方块标签
	 *
	 * @param provider 方块标签提供器
	 */
	public static void addBlockTags(RegistrateTagsProvider.IntrinsicImpl<Block> provider) {
		provider.addTag(EtBlockTags.INCORRECT_FOR_FLINT_TOOL)
				.addTag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
				.addTag(Tags.Blocks.ORES);

		// 可用于敲燧石或打制石器的岩石
		provider.addTag(EtBlockTags.KNAPPING_SURFACES)
				.add(Blocks.STONE)
				.add(Blocks.COBBLESTONE)
				.add(Blocks.ANDESITE)
				.add(Blocks.BASALT)
				.add(Blocks.GRANITE)
				.add(Blocks.DIORITE)
				.add(Blocks.DEEPSLATE);
	}
}