package cn.erhio.erhiotech.tags;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

/**
 * 块标签工具类
 */
public class EtBlockTags {
	public static final TagKey<Block>
			INCORRECT_FOR_FLINT_TOOL,
			KNAPPING_SURFACES;

	static {
		INCORRECT_FOR_FLINT_TOOL = TagsBuilder.block("incorrect_for_flint_tool").erhioTech();
		KNAPPING_SURFACES = TagsBuilder.block("knapping_surfaces").erhioTech();
	}
}