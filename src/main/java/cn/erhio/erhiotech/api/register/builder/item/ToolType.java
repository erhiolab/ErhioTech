package cn.erhio.erhiotech.api.register.builder.item;

import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import cn.erhio.erhiotech.tags.EtItemTags;
import lombok.Getter;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.Locale;

/**
 * @author Erhai_lake
 */
@Getter
public enum ToolType {
	HAMMER(EtItemTags.HAMMER, 1.35F, -3.0F, -3.0F),
	AXE(ItemTags.AXES, 1.65F, -2.0F, -3.0F),
	PICKAXE(ItemTags.PICKAXES, 1.35F, -2.0F, -1.0F),
	SHOVEL(ItemTags.SHOVELS, 1.9F, -3.5F, -2.5F),
	HOE(ItemTags.HOES, 1.4F, -2.0F, -3.0F),
	SWORD(ItemTags.SWORDS, 1.0F, 0.0F, 0.0F);

	private final TagKey<Item> tag;
	private final TagKey<Item> headTag;
	private final float scale;
	private final float offsetX;
	private final float offsetY;
	private final String path;
	private final String head;
	private final String handle;

	// 根据每张贴图的非透明区域设置零件图标
	ToolType(TagKey<Item> tag, float scale, float offsetX, float offsetY) {
		this.tag = tag;
		this.scale = scale;
		this.offsetX = offsetX;
		this.offsetY = offsetY;
		path = name().toLowerCase(Locale.ROOT);
		headTag = TagsBuilder.item("tool_heads/" + path).erhioTech();
		head = "item/tool/color/" + path + "/head";
		handle = "item/tool/color/" + path + "/handle";
	}
}