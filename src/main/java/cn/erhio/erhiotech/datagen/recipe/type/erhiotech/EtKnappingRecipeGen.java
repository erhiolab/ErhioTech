package cn.erhio.erhiotech.datagen.recipe.type.erhiotech;

import cn.erhio.erhiotech.api.data.recipe.builder.knapping.Catalyst;
import cn.erhio.erhiotech.api.data.recipe.builder.knapping.KnappingBuilder;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import cn.erhio.erhiotech.tags.EtItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

import java.util.concurrent.CompletableFuture;

public class EtKnappingRecipeGen extends EtRecipeProvider {
	public EtKnappingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	public static void addRecipes(RecipeOutput output) {
		addStoneTools(output);
	}

	/**
	 * 生成全部石制工具头的打制配方
	 */
	private static void addStoneTools(RecipeOutput output) {
		String stone = "stone/";

		KnappingBuilder.create(EtToolHeads.STONE_HAMMER_HEAD)
				.pattern("       ")
				.pattern(" ##### ")
				.pattern("#######")
				.pattern("#######")
				.pattern("#######")
				.pattern(" ##### ")
				.pattern("       ")
				.material(EtItemTags.STONE_PIECES, 4)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING + stone + "hammer"));

		KnappingBuilder.create(EtToolHeads.STONE_AXE_HEAD)
				.pattern("##     ")
				.pattern("####   ")
				.pattern("###### ")
				.pattern("#######")
				.pattern("###### ")
				.pattern("####   ")
				.pattern("##     ")
				.material(EtItemTags.STONE_PIECES, 3)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING + stone + "axe"));

		KnappingBuilder.create(EtToolHeads.STONE_PICKAXE_HEAD)
				.pattern("       ")
				.pattern("  ###  ")
				.pattern(" ##### ")
				.pattern("#######")
				.pattern("## # ##")
				.pattern("#     #")
				.pattern("       ")
				.material(EtItemTags.STONE_PIECES, 3)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING + stone + "pickaxe"));

		KnappingBuilder.create(EtToolHeads.STONE_SHOVEL_HEAD)
				.pattern("  ###  ")
				.pattern("  ###  ")
				.pattern(" ##### ")
				.pattern(" ##### ")
				.pattern(" ##### ")
				.pattern("  ###  ")
				.pattern("   #   ")
				.material(EtItemTags.STONE_PIECES, 2)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING + stone + "shovel"));

		KnappingBuilder.create(EtToolHeads.STONE_HOE_HEAD)
				.pattern("       ")
				.pattern(" ##### ")
				.pattern("###### ")
				.pattern("##  ## ")
				.pattern("##     ")
				.pattern("#      ")
				.pattern("       ")
				.material(EtItemTags.STONE_PIECES, 2)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING  + stone+ "hoe"));

		KnappingBuilder.create(EtToolHeads.STONE_SWORD_HEAD)
				.pattern("   #   ")
				.pattern("  ###  ")
				.pattern("  ###  ")
				.pattern("  ###  ")
				.pattern("  ###  ")
				.pattern(" ##### ")
				.pattern("   #   ")
				.material(EtItemTags.STONE_PIECES, 3)
				.catalyst(Catalyst.ofItem(EtItems.FLINT_FLAKE))
				.catalyst(Catalyst.ofItem(EtTools.STONE_HAMMER, 1, 1))
				.save(output, save(KNAPPING + stone + "sword"));
	}
}