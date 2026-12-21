package cn.erhio.erhiotech.api.data.tags.type;

import cn.erhio.erhiotech.api.data.tags.AbstractTagBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ItemTag extends AbstractTagBuilder<Item> {
	public ItemTag(String name) {
		super(name);
	}

	@Override
	protected TagKey<Item> create(ResourceLocation id) {
		return ItemTags.create(id);
	}
}