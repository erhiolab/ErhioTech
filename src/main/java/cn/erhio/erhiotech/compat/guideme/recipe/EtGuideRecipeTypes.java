package cn.erhio.erhiotech.compat.guideme.recipe;

import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import cn.erhio.erhiotech.compat.guideme.recipe.knapping.GuideKnappingRecipe;
import guideme.compiler.tags.RecipeTypeMappingSupplier;

public class EtGuideRecipeTypes implements RecipeTypeMappingSupplier {
	// 把打制配方接入指南的配方框
	@Override
	public void collect(RecipeTypeMappings mappings) {
		mappings.add(EtRecipeTypes.KNAPPING.getRecipeType(), GuideKnappingRecipe::knapping);
	}
}