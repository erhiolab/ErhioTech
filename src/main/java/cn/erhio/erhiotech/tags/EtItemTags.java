package cn.erhio.erhiotech.tags;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/**
 * 物品标签工具类
 */
public class EtItemTags {
	public static final TagKey<Item>
			STONE_PIECES,
			PLANK_AXES,
			TOOL_HEADS,
			HIDDEN_FROM_RECIPE_VIEWERS,
			FLINTS,
			HAMMER;

	static {
		STONE_PIECES = TagsBuilder.item("stone_pieces").erhioTech();
		HIDDEN_FROM_RECIPE_VIEWERS = TagsBuilder.item("hidden_from_recipe_viewers").common();
		TOOL_HEADS = TagsBuilder.item("tool_heads").erhioTech();
		PLANK_AXES = TagsBuilder.item("plank_axes").erhioTech();
		FLINTS = TagsBuilder.item("flints").common();
		HAMMER = TagsBuilder.item("tools/hammer").common();
	}
}