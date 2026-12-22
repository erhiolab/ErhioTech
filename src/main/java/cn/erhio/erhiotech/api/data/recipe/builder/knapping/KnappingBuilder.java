package cn.erhio.erhiotech.api.data.recipe.builder.knapping;

import cn.erhio.erhiotech.api.data.recipe.builder.IRecipeBuilderSugar;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Erhai_lake
 */
public class KnappingBuilder implements IRecipeBuilderSugar<KnappingBuilder> {
	private final List<String> pattern = new ArrayList<>();
	private final List<KnappingCatalyst> catalysts = new ArrayList<>();
	private final List<SizedIngredient> materials = new ArrayList<>();
	private final ItemStack result;
	private ICondition condition;

	private KnappingBuilder(ItemStack result) {
		this.result = result;
	}

	// 以产物创建构建器
	public static KnappingBuilder create(ItemStack result) {
		return new KnappingBuilder(result);
	}

	public static KnappingBuilder create(Item result) {
		return create(result.getDefaultInstance());
	}

	public static KnappingBuilder create(NonNullSupplier<? extends Item> result) {
		return create(result.get().getDefaultInstance());
	}

	// 设置配方的加载条件
	@Override
	public KnappingBuilder withCondition(ICondition condition) {
		this.condition = condition;
		return this;
	}

	// 追加一行图样
	public KnappingBuilder pattern(String pattern) {
		this.pattern.add(pattern);
		return this;
	}

	// 追加一个物品用料候选
	public KnappingBuilder material(ItemLike item) {
		return material(item, 1);
	}

	// 追加一个带数量的物品用料候选
	public KnappingBuilder material(ItemLike item, int count) {
		materials.add(SizedIngredient.of(item, count));
		return this;
	}

	// 追加一个标签用料候选
	public KnappingBuilder material(TagKey<Item> tag) {
		return material(tag, 1);
	}

	// 追加一个带数量的标签用料候选
	public KnappingBuilder material(TagKey<Item> tag, int count) {
		materials.add(SizedIngredient.of(tag, count));
		return this;
	}

	// 追加一个催化剂候选
	public KnappingBuilder catalyst(Catalyst catalyst) {
		catalysts.add(catalyst.build());
		return this;
	}

	@Override
	public void save(RecipeOutput output, ResourceLocation id) {
		requireNonEmpty(pattern, "pattern", id);
		requireNonEmpty(catalysts, "catalysts", id);
		requireNonEmpty(materials, "materials", id);
		requireNonNull(result, "result", id);

		KnappingRecipe recipe = new KnappingRecipe(pattern, catalysts, materials, result);

		if (condition != null) {
			output.accept(id, recipe, null, condition);
		} else {
			output.accept(id, recipe, null);
		}
	}
}