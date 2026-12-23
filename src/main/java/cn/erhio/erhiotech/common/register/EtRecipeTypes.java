package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.register.builder.recipe.RecipeEntry;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.recipe.drying.DryingSerializer;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingSerializer;

public class EtRecipeTypes {
	public static final RecipeEntry<KnappingRecipe> KNAPPING;
	public static final RecipeEntry<DryingRecipe> DRYING;

	static {
		KNAPPING = EtApis.REGISTRATE.recipe("knapping", KnappingSerializer::new)
				.register();
		DRYING = EtApis.REGISTRATE.recipe("drying", DryingSerializer::new)
				.register();
	}

	public static void init() {
	}
}