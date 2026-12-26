package cn.erhio.erhiotech.compat.guideme;

import cn.erhio.erhiotech.client.knapping.KnappingScreen;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import cn.erhio.erhiotech.common.register.item.EtTools;
import guideme.compiler.tags.RecipeTypeMappingSupplier;
import guideme.document.LytSize;
import guideme.document.block.AlignItems;
import guideme.document.block.LytBlock;
import guideme.document.block.LytGuiSprite;
import guideme.document.block.LytHBox;
import guideme.document.block.LytSlot;
import guideme.document.block.LytSlotGrid;
import guideme.document.block.LytVBox;
import guideme.document.block.recipes.LytStandardRecipeBox;
import guideme.render.GuiAssets;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.ArrayList;
import java.util.List;

public class EtGuideRecipeTypes implements RecipeTypeMappingSupplier {
	// 把打制配方接入指南的配方框
	@Override
	public void collect(RecipeTypeMappings mappings) {
		mappings.add(EtRecipeTypes.KNAPPING.getRecipeType(), EtGuideRecipeTypes::knapping);
	}

	// 打制配方以图样作自定义主体
	private static LytBlock knapping(RecipeHolder<KnappingRecipe> holder) {
		KnappingRecipe recipe = holder.value();

		return LytStandardRecipeBox.builder()
				.icon(EtTools.STONE_HAMMER.asStack())
				.title(KnappingScreen.text("title").getString())
				.customBody(createBody(recipe))
				.build(holder);
	}

	// 用料, 图样, 箭头与产物排成一行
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

	private static LytSlotGrid createCatalysts(KnappingRecipe recipe) {
		List<Ingredient> ingredients = new ArrayList<>();
		for (KnappingCatalyst catalyst : recipe.getCatalysts()) {
			ingredients.add(catalyst.getIngredient());
		}
		return LytSlotGrid.row(ingredients, true);
	}
}