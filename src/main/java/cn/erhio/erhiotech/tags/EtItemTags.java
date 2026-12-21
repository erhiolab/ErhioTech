package cn.erhio.erhiotech.tags;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class EtItemTags {
	public static final TagKey<Item>
			STONE_PIECES,
			HIDDEN_FROM_RECIPE_VIEWERS,
			FLINTS;

	static {
		STONE_PIECES = TagsBuilder.item("stone_pieces").erhioTech();
		HIDDEN_FROM_RECIPE_VIEWERS = TagsBuilder.item("hidden_from_recipe_viewers").common();
		FLINTS = TagsBuilder.item("flints").common();
	}
}