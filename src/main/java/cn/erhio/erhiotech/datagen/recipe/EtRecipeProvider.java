package cn.erhio.erhiotech.datagen.recipe;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.datagen.recipe.type.vanilla.EtCookingRecipeGen;
import cn.erhio.erhiotech.datagen.recipe.type.vanilla.EtCraftingRecipeGen;
import lombok.RequiredArgsConstructor;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class EtRecipeProvider extends RecipeProvider {
	protected static final String SHAPED = "crafting/shaped/";
	protected static final String SHAPELESS = "crafting/shapeless/";
	protected static final String COOKING = "cooking/campfire/";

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
	 * 包装输出, 写出原版命名空间配方时丢弃成就
	 */
	protected static RecipeOutput vanillaOutput(RecipeOutput output) {
		return new VanillaRecipeOutput(output);
	}

	/**
	 * 生成模组内全部配方
	 */
	@Override
	protected void buildRecipes(@NotNull RecipeOutput output) {
		EtCraftingRecipeGen.addRecipes(output);
		EtCookingRecipeGen.addRecipes(output);
	}

	/**
	 * 丢弃成就的配方输出, 用于覆盖原版配方
	 */
	@RequiredArgsConstructor
	private static class VanillaRecipeOutput implements RecipeOutput {
		private final RecipeOutput delegate;

		@Override
		public void accept(ResourceLocation id, Recipe<?> recipe, @Nullable AdvancementHolder advancement, ICondition... conditions) {
			delegate.accept(id, recipe, null, conditions);
		}

		@Override
		public Advancement.Builder advancement() {
			return delegate.advancement();
		}
	}
}