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

/**
 * 模组配方的数据生成入口
 */
public class EtRecipeProvider extends RecipeProvider {
	protected static final String SHAPED = "crafting/shaped/";
	protected static final String SHAPELESS = "crafting/shapeless/";
	protected static final String COOKING = "cooking/campfire/";
	protected static final String KNAPPING = "knapping/";
	protected static final String DRYING = "drying/";

	/**
	 * 初始化配方生成器
	 *
	 * @param output 数据包输出位置
	 * @param future 注册表查询的异步结果
	 */
	public EtRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	/**
	 * 构建模组命名空间内的配方 ID
	 *
	 * @param path 配方相对路径
	 * @return 带模组命名空间的资源标识
	 */
	protected static ResourceLocation save(String path) {
		return EtApis.loadResource(path);
	}

	/**
	 * 调用合成, 营火烹饪, 打制和晾晒配方生成器
	 *
	 * @param output 配方输出
	 */
	@Override
	protected void buildRecipes(@NotNull RecipeOutput output) {
		EtCraftingRecipeGen.addRecipes(output);
		EtCookingRecipeGen.addRecipes(output);
		EtKnappingRecipeGen.addRecipes(output);
		EtDryingRecipeGen.addRecipes(output);
	}
}