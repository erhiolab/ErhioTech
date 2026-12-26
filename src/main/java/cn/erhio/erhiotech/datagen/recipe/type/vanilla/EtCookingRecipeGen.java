package cn.erhio.erhiotech.datagen.recipe.type.vanilla;

import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

/**
 * 营火烹饪配方生成器
 */
public class EtCookingRecipeGen extends EtRecipeProvider {
	/**
	 * 营火烹饪时间
	 */
	private static final int COOKING_TIME = 300;

	/**
	 * 初始化营火烹饪配方生成器
	 *
	 * @param output 数据包输出位置
	 * @param future 注册表查询的异步结果
	 */
	public EtCookingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	/**
	 * 生成全部营火烹饪配方
	 */
	public static void addRecipes(RecipeOutput output) {
		// 牛肉->熟牛排
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(EtFoods.BEEF_SLICE), RecipeCategory.FOOD, EtFoods.COOKED_BEEF_SLICE, 0.15F, COOKING_TIME)
				.unlockedBy("slice", has(EtFoods.BEEF_SLICE))
				.save(output, save(COOKING + "food/slice/beef"));

		// 鸡肉->熟鸡排
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(EtFoods.CHICKEN_SLICE), RecipeCategory.FOOD, EtFoods.COOKED_CHICKEN_SLICE, 0.15F, COOKING_TIME)
				.unlockedBy("slice", has(EtFoods.CHICKEN_SLICE))
				.save(output, save(COOKING + "food/slice/chicken"));

		// 羊肉->熟羊排
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(EtFoods.MUTTON_SLICE), RecipeCategory.FOOD, EtFoods.COOKED_MUTTON_SLICE, 0.15F, COOKING_TIME)
				.unlockedBy("slice", has(EtFoods.MUTTON_SLICE))
				.save(output, save(COOKING + "food/slice/mutton"));

		// 猪肉->熟猪排
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(EtFoods.PORKCHOP_SLICE), RecipeCategory.FOOD, EtFoods.COOKED_PORKCHOP_SLICE, 0.15F, COOKING_TIME)
				.unlockedBy("slice", has(EtFoods.PORKCHOP_SLICE))
				.save(output, save(COOKING + "food/slice/porkchop"));

		// 兔肉->熟兔排
		SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(EtFoods.RABBIT_SLICE), RecipeCategory.FOOD, EtFoods.COOKED_RABBIT_SLICE, 0.15F, COOKING_TIME)
				.unlockedBy("slice", has(EtFoods.RABBIT_SLICE))
				.save(output, save(COOKING + "food/slice/rabbit"));
	}
}