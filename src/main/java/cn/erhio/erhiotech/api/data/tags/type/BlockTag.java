package cn.erhio.erhiotech.api.data.tags.type;

import cn.erhio.erhiotech.api.data.tags.AbstractTagBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class BlockTag extends AbstractTagBuilder<Block> {
	public BlockTag(String name) {
		super(name);
	}

	@Override
	protected TagKey<Block> create(ResourceLocation id) {
		return BlockTags.create(id);
	}
}