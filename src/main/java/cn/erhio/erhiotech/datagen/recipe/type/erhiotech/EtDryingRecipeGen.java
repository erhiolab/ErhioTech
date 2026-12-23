package cn.erhio.erhiotech.datagen.recipe.type.erhiotech;

import cn.erhio.erhiotech.api.data.recipe.builder.drying.DryingBuilder;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class EtDryingRecipeGen extends EtRecipeProvider {
	public EtDryingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	public static void addRecipes(RecipeOutput output) {
		addMaterial(output);
	}

	// 生成全部晾晒配方
	private static void addMaterial(RecipeOutput output) {
		DryingBuilder.create(Items.STICK)
				.ingredient(Items.WHEAT)
				.timeSeconds(5)
				.save(output, save(DRYING + "wheat"));
	}
}