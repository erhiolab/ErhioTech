package cn.erhio.erhiotech.datagen.recipe;

import cn.erhio.erhiotech.api.EtApis;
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

	public EtRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	protected static ResourceLocation save(String path) {
		return EtApis.loadResource(path);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput output) {
	}
}