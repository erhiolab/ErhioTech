package cn.erhio.erhiotech.datagen.recipe.type.vanilla;

import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

import java.util.concurrent.CompletableFuture;

public class EtCraftingRecipeGen extends EtRecipeProvider {
	public EtCraftingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	public static void addRecipes(RecipeOutput output) {

	}

	private static void addShaped(RecipeOutput output) {

	}

	private static void addShapeless(RecipeOutput output) {

	}
}