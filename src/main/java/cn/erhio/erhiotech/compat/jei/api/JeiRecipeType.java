package cn.erhio.erhiotech.compat.jei.api;

import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.world.item.crafting.RecipeHolder;

public class JeiRecipeType {
	public static final RecipeType<RecipeHolder<KnappingRecipe>> KNAPPING;

	static {
		KNAPPING = RecipeType.createFromVanilla(EtRecipeTypes.KNAPPING.getRecipeType());
	}
}