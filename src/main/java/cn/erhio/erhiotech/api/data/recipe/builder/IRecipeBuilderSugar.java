package cn.erhio.erhiotech.api.data.recipe.builder;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.NotCondition;

import java.util.Collection;

/**
 * @author Erhai_lake
 */
public interface IRecipeBuilderSugar<SELF extends IRecipeBuilderSugar<SELF>> {
	// 设置配方的加载条件
	SELF withCondition(ICondition condition);

	// 设置为模组加载时生效的条件
	default SELF whenModLoaded(String modid) {
		return withCondition(new ModLoadedCondition(modid));
	}

	// 设置为模组未加载时生效的条件
	default SELF whenModMissing(String modid) {
		return withCondition(new NotCondition(new ModLoadedCondition(modid)));
	}

	// 将配方写出到数据生成输出
	void save(RecipeOutput output, ResourceLocation id);

	default void requireNonEmpty(Collection<?> collection, String name, ResourceLocation id) {
		if (collection.isEmpty()) {
			throw new IllegalStateException("Missing '" + name + "' for recipe " + id);
		}
	}

	default void requireNonNull(Object object, String name, ResourceLocation id) {
		if (object == null) {
			throw new IllegalStateException("Missing '" + name + "' for recipe " + id);
		}
	}
}