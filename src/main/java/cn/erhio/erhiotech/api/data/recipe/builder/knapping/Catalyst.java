package cn.erhio.erhiotech.api.data.recipe.builder.knapping;

import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

/**
 * @author Erhai_lake
 */
public class Catalyst {
	private final Ingredient ingredient;
	private final int count;
	private final int tolerance;

	private Catalyst(Ingredient ingredient, int count, int tolerance) {
		this.ingredient = ingredient;
		this.count = count;
		this.tolerance = tolerance;
	}

	public static Catalyst ofItem(ItemLike item) {
		return ofItem(item, 1, 0);
	}

	public static Catalyst ofItem(ItemLike item, int count) {
		return ofItem(item, count, 0);
	}

	public static Catalyst ofItem(ItemLike item, int count, int tolerance) {
		return new Catalyst(Ingredient.of(item), count, tolerance);
	}

	public static Catalyst ofTag(TagKey<Item> tag) {
		return ofTag(tag, 1, 0);
	}

	public static Catalyst ofTag(TagKey<Item> tag, int count) {
		return ofTag(tag, count, 0);
	}

	public static Catalyst ofTag(TagKey<Item> tag, int count, int tolerance) {
		return new Catalyst(Ingredient.of(tag), count, tolerance);
	}

	public static Catalyst ofTagId(ResourceLocation tag) {
		return ofTag(ItemTags.create(tag), 1, 0);
	}

	public static Catalyst ofTagId(ResourceLocation tag, int count) {
		return ofTag(ItemTags.create(tag), count, 0);
	}

	public static Catalyst ofTagId(ResourceLocation tag, int count, int tolerance) {
		return new Catalyst(Ingredient.of(ItemTags.create(tag)), count, tolerance);
	}

	public KnappingCatalyst build() {
		return new KnappingCatalyst(ingredient, count, tolerance);
	}
}