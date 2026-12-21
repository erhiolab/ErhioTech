package cn.erhio.erhiotech.tags;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class EtBlockTags {
	public static final TagKey<Block>
			INCORRECT_FOR_FLINT_TOOL;

	static {
		INCORRECT_FOR_FLINT_TOOL = TagsBuilder.block("incorrect_for_flint_tool").erhioTech();
	}
}