package cn.erhio.erhiotech.compat.guideme.recipe.knapping;

import cn.erhio.erhiotech.client.knapping.KnappingScreen;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.item.EtTools;
import guideme.document.LytSize;
import guideme.document.block.*;
import guideme.document.block.recipes.LytStandardRecipeBox;
import guideme.render.GuiAssets;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.ArrayList;
import java.util.List;

/**
 * GuideME 石器打制配方布局
 */
public class GuideKnappingRecipe {
	/**
	 * 创建以石锤为图标的打制配方框
	 *
	 * @param holder 打制配方条目
	 * @return 指南配方框
	 */
	public static LytBlock knapping(RecipeHolder<KnappingRecipe> holder) {
		KnappingRecipe recipe = holder.value();

		return LytStandardRecipeBox.builder()
				.icon(EtTools.STONE_HAMMER.asStack())
				.title(KnappingScreen.text("title").getString())
				.customBody(createBody(recipe))
				.build(holder);
	}

	/**
	 * 排列材料, 打制图样, 产物和可用工具
	 *
	 * @param recipe 打制配方
	 * @return 配方框的内容区
	 */
	private static LytBlock createBody(KnappingRecipe recipe) {
		LytVBox materials = new LytVBox();
		for (SizedIngredient material : recipe.getMaterials()) {
			materials.append(new LytSlot(material.getItems()[0].copyWithCount(material.count())));
		}

		LytHBox row = new LytHBox();
		row.setGap(4);
		row.setAlignItems(AlignItems.CENTER);
		row.setWrap(false);
		row.append(materials);
		row.append(new KnappingPatternBlock(recipe));
		row.append(new LytGuiSprite(GuiAssets.ARROW, new LytSize(24, 17)));
		row.append(new LytSlot(recipe.getResult().copy()));

		LytVBox box = new LytVBox();
		box.setGap(4);
		box.append(row);
		if (!recipe.getCatalysts().isEmpty()) {
			box.append(createCatalysts(recipe));
		}
		return box;
	}

	/**
	 * 按配方中的顺序排列可用工具
	 *
	 * @param recipe 打制配方
	 * @return 展示可用工具的一行物品槽
	 */
	private static LytSlotGrid createCatalysts(KnappingRecipe recipe) {
		List<Ingredient> ingredients = new ArrayList<>();
		for (KnappingCatalyst catalyst : recipe.getCatalysts()) {
			ingredients.add(catalyst.getIngredient());
		}
		return LytSlotGrid.row(ingredients, true);
	}
}