package cn.erhio.erhiotech.compat.jei.api;

import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import lombok.experimental.UtilityClass;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;

/**
 * 将模组配方类型对应到 JEI 分类
 */
@UtilityClass
public class JeiRecipeType {
	public final RecipeType<RecipeHolder<KnappingRecipe>> KNAPPING;
	public final RecipeType<RecipeHolder<DryingRecipe>> DRYING;

	static {
		KNAPPING = addType(EtRecipeTypes.KNAPPING.getRecipeType());
		DRYING = addType(EtRecipeTypes.DRYING.getRecipeType());
	}

	/**
	 * 从游戏配方类型创建 JEI 配方类型
	 *
	 * @param <T>    对应的配方类
	 * @param recipe 游戏配方类型
	 * @return 使用配方条目的 JEI 配方类型
	 */
	private <T extends Recipe<?>> RecipeType<RecipeHolder<T>> addType(net.minecraft.world.item.crafting.RecipeType<T> recipe) {
		return RecipeType.createFromVanilla(recipe);
	}
}