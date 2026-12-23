package cn.erhio.erhiotech.datagen.recipe;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.datagen.recipe.type.erhiotech.EtDryingRecipeGen;
import cn.erhio.erhiotech.datagen.recipe.type.erhiotech.EtKnappingRecipeGen;
import cn.erhio.erhiotech.datagen.recipe.type.vanilla.EtCookingRecipeGen;
import cn.erhio.erhiotech.datagen.recipe.type.vanilla.EtCraftingRecipeGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class EtRecipeProvider extends RecipeProvider {
	protected static final String SHAPED = "crafting/shaped/";
	protected static final String SHAPELESS = "crafting/shapeless/";
	protected static final String COOKING = "cooking/campfire/";
	protected static final String KNAPPING = "knapping/";
	protected static final String DRYING = "drying/";

	public EtRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	/**
	 * 生成模组命名空间内的配方资源路径
	 */
	protected static ResourceLocation save(String path) {
		return EtApis.loadResource(path);
	}

	/**
	 * 生成模组内全部配方
	 */
	@Override
	protected void buildRecipes(@NotNull RecipeOutput output) {
		EtCraftingRecipeGen.addRecipes(output);
		EtCookingRecipeGen.addRecipes(output);
		EtKnappingRecipeGen.addRecipes(output);
		EtDryingRecipeGen.addRecipes(output);
	}
}