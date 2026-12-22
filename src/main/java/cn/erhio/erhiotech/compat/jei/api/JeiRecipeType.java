package cn.erhio.erhiotech.compat.jei.api;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import mezz.jei.api.recipe.RecipeType;

public class JeiRecipeType {
	public static final RecipeType<KnappingPattern> KNAPPING;

	static {
		KNAPPING = addType("knapping", KnappingPattern.class);
	}

	private static <T> RecipeType<T> addType(String path, Class<? extends T> recipeClass) {
		return RecipeType.create(ErhioTech.MODID, path, recipeClass);
	}
}