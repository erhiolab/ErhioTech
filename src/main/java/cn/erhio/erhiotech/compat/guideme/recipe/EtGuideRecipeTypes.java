package cn.erhio.erhiotech.compat.guideme.recipe;

import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import cn.erhio.erhiotech.compat.guideme.recipe.knapping.GuideKnappingRecipe;
import guideme.compiler.tags.RecipeTypeMappingSupplier;

/**
 * GuideME 配方类型映射入口
 */
public class EtGuideRecipeTypes implements RecipeTypeMappingSupplier {
	/**
	 * 将石器打制配方映射为指南中的配方框
	 *
	 * @param mappings GuideME 配方类型映射表
	 */
	@Override
	public void collect(RecipeTypeMappings mappings) {
		mappings.add(EtRecipeTypes.KNAPPING.getRecipeType(), GuideKnappingRecipe::knapping);
	}
}