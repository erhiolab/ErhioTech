package cn.erhio.erhiotech.tags;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class EtItemTags {
	public static final TagKey<Item> STONE_PIECES;

	static {
		STONE_PIECES = TagsBuilder.item("stone_pieces").erhioTech();
	}
}