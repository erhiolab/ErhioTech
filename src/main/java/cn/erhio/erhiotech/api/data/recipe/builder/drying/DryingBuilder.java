package cn.erhio.erhiotech.api.data.recipe.builder.drying;

import cn.erhio.erhiotech.api.data.recipe.builder.IRecipeBuilderSugar;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;

/**
 * @author Erhai_lake
 */
public class DryingBuilder implements IRecipeBuilderSugar<DryingBuilder> {
	private Ingredient ingredient;
	private int time;
	private final ItemStack result;
	private ICondition condition;

	private DryingBuilder(ItemStack result) {
		this.result = result;
	}

	public static DryingBuilder create(ItemStack result) {
		return new DryingBuilder(result);
	}

	public static DryingBuilder create(Item result) {
		return create(result.getDefaultInstance());
	}

	public static DryingBuilder create(NonNullSupplier<? extends Item> result) {
		return create(result.get().getDefaultInstance());
	}

	public DryingBuilder ingredient(ItemLike item) {
		ingredient = Ingredient.of(item);
		return this;
	}

	public DryingBuilder ingredient(TagKey<Item> tag) {
		ingredient = Ingredient.of(tag);
		return this;
	}

	public DryingBuilder time(int time) {
		this.time = time;
		return this;
	}

	public DryingBuilder timeSeconds(int seconds) {
		return time(20 * seconds);
	}

	@Override
	public DryingBuilder withCondition(ICondition condition) {
		this.condition = condition;
		return this;
	}

	@Override
	public void save(RecipeOutput output, ResourceLocation id) {
		requireNonNull(ingredient, "ingredient", id);
		requireNonNull(result, "result", id);

		DryingRecipe recipe = new DryingRecipe(ingredient, result, time);

		if (condition != null) {
			output.accept(id, recipe, null, condition);
		} else {
			output.accept(id, recipe, null);
		}
	}
}