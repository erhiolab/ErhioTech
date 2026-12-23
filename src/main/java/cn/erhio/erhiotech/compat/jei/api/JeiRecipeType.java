package cn.erhio.erhiotech.compat.jei.api;

import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import lombok.experimental.UtilityClass;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;

@UtilityClass
public class JeiRecipeType {
	public final RecipeType<RecipeHolder<KnappingRecipe>> KNAPPING;
	public final RecipeType<RecipeHolder<DryingRecipe>> DRYING;

	static {
		KNAPPING = addType(EtRecipeTypes.KNAPPING.getRecipeType());
		DRYING = addType(EtRecipeTypes.DRYING.getRecipeType());
	}

	private <T extends Recipe<?>> RecipeType<RecipeHolder<T>> addType(net.minecraft.world.item.crafting.RecipeType<T> recipe) {
		return RecipeType.createFromVanilla(recipe);
	}
}