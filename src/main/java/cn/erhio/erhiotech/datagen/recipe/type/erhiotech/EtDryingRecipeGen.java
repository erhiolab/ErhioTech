package cn.erhio.erhiotech.datagen.recipe.type.erhiotech;

import cn.erhio.erhiotech.api.data.recipe.builder.drying.DryingBuilder;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

/**
 * 晾晒配方生成器
 */
public class EtDryingRecipeGen extends EtRecipeProvider {
	/**
	 * 初始化晾晒配方生成器
	 *
	 * @param output 数据包输出位置
	 * @param future 注册表查询的异步结果
	 */
	public EtDryingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	/**
	 * 生成全部晾晒配方
	 *
	 * @param output 配方输出
	 */
	public static void addRecipes(RecipeOutput output) {
		addMaterial(output);
	}

	/**
	 * 生成小麦晾晒为木棍的配方
	 *
	 * @param output 配方输出
	 */
	private static void addMaterial(RecipeOutput output) {
		// 小麦->木棍
		DryingBuilder.create(Items.STICK)
				.ingredient(Items.WHEAT)
				.timeSeconds(5)
				.save(output, save(DRYING + "wheat"));
	}
}