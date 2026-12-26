package cn.erhio.erhiotech.datagen.recipe.type.vanilla;

import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import cn.erhio.erhiotech.tags.EtItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

/**
 * 生成所有有序与无序配方
 */
public class EtCraftingRecipeGen extends EtRecipeProvider {
	/**
	 * 初始化合成配方生成器
	 *
	 * @param output 数据包输出位置
	 * @param future 注册表查询的异步结果
	 */
	public EtCraftingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	/**
	 * 生成本类中的全部有序与无序配方
	 *
	 * @param output 配方输出
	 */
	public static void addRecipes(RecipeOutput output) {
		addShaped(output);
		addShapeless(output);
	}

	/**
	 * 生成全部有序配方
	 *
	 * @param output 配方输出
	 */
	private static void addShaped(RecipeOutput output) {
		addTools(output);
		addMaterial(output);
		addWorkbench(output);
	}

	/**
	 * 生成全部无序配方
	 *
	 * @param output 配方输出
	 */
	private static void addShapeless(RecipeOutput output) {
		addPieces(output);
		addFood(output);
		addPlanks(output);
	}

	/**
	 * 生成石制工具, 燧石工具和钻木取火器的有序配方
	 *
	 * @param output 配方输出
	 */
	private static void addTools(RecipeOutput output) {
		// 使用工具头, 草绳和木棍组装石制工具
		tool(output, EtTools.STONE_HAMMER, EtToolHeads.STONE_HAMMER_HEAD, "hammer");
		tool(output, EtTools.STONE_AXE, EtToolHeads.STONE_AXE_HEAD, "axe");
		tool(output, EtTools.STONE_PICKAXE, EtToolHeads.STONE_PICKAXE_HEAD, "pickaxe");
		tool(output, EtTools.STONE_SHOVEL, EtToolHeads.STONE_SHOVEL_HEAD, "shovel");
		tool(output, EtTools.STONE_HOE, EtToolHeads.STONE_HOE_HEAD, "hoe");
		tool(output, EtTools.STONE_SWORD, EtToolHeads.STONE_SWORD_HEAD, "sword");

		// 燧石斧
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EtTools.FLINT_AXE)
				.pattern("AA")
				.pattern("BC")
				.define('A', EtItems.FLINT_FLAKE)
				.define('B', Tags.Items.RODS_WOODEN)
				.define('C', Tags.Items.STRINGS)
				.unlockedBy("flint", has(EtItems.FLINT_FLAKE))
				.save(output, save(SHAPED + "tools/flint/axe"));

		// 燧石小刀
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EtTools.FLINT_KNIFE)
				.pattern("AB")
				.pattern("C ")
				.define('A', EtItems.FLINT_FLAKE)
				.define('B', Tags.Items.STRINGS)
				.define('C', Tags.Items.RODS_WOODEN)
				.unlockedBy("flint", has(EtItems.FLINT_FLAKE))
				.save(output, save(SHAPED + "tools/flint/knife"));

		// 燧石镐
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EtTools.FLINT_PICKAXE)
				.pattern("AB")
				.pattern("AC")
				.define('A', EtItems.FLINT_FLAKE)
				.define('B', Tags.Items.STRINGS)
				.define('C', Tags.Items.RODS_WOODEN)
				.unlockedBy("flint", has(EtItems.FLINT_FLAKE))
				.save(output, save(SHAPED + "tools/flint/pickaxe"));

		// 燧石铲
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EtTools.FLINT_SHOVEL)
				.pattern("A ")
				.pattern("BC")
				.define('A', EtItems.FLINT_FLAKE)
				.define('B', Tags.Items.STRINGS)
				.define('C', Tags.Items.RODS_WOODEN)
				.unlockedBy("flint", has(EtItems.FLINT_FLAKE))
				.save(output, save(SHAPED + "tools/flint/shovel"));

		// 钻木取火器
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, EtTools.FIRE_DRILL)
				.pattern("AB")
				.pattern("CA")
				.define('A', Tags.Items.RODS_WOODEN)
				.define('B', Tags.Items.STRINGS)
				.define('C', ItemTags.PLANKS)
				.unlockedBy("planks", has(ItemTags.PLANKS))
				.save(output, save(SHAPED + "tools/fire_drill"));
	}

	/**
	 * 生成石制工具头, 草绳与木棍的组装配方
	 *
	 * @param output 配方输出
	 * @param tool   组装后的工具
	 * @param head   打制出的工具头
	 * @param path   配方路径
	 */
	private static void tool(RecipeOutput output, ItemLike tool, ItemLike head, String path) {
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, tool)
				.pattern("HR")
				.pattern("S ")
				.pattern("S ")
				.define('H', head)
				.define('R', EtItems.GRASS_ROPE)
				.define('S', Tags.Items.RODS_WOODEN)
				.unlockedBy("has_head", has(head))
				.save(output, save(SHAPED + "tools/stone/" + path));
	}

	/**
	 * 生成草绳的有序配方
	 *
	 * @param output 配方输出
	 */
	private static void addMaterial(RecipeOutput output) {
		// 植物纤维 -> 草绳
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EtItems.GRASS_ROPE)
				.pattern("AA")
				.pattern("A ")
				.define('A', EtItems.PLANT_FIBER)
				.unlockedBy("fiber", has(EtItems.PLANT_FIBER))
				.save(output, save(SHAPED + "material/grass_rope"));
	}

	/**
	 * 生成营火与工作台的有序配方
	 *
	 * @param output 配方输出
	 */
	private static void addWorkbench(RecipeOutput output) {
		// 营火
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.CAMPFIRE)
				.pattern(" A ")
				.pattern("ABA")
				.pattern("CCC")
				.define('A', Tags.Items.RODS_WOODEN)
				.define('B', EtItems.PLANT_FIBER)
				.define('C', ItemTags.LOGS)
				.unlockedBy("logs", has(ItemTags.LOGS))
				.save(output, save(SHAPED + "workbench/campfire"));

		// 工作台
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.CRAFTING_TABLE)
				.pattern("AA")
				.pattern("BC")
				.define('A', EtItemTags.FLINTS)
				.define('B', ItemTags.LOGS)
				.define('C', ItemTags.PLANKS)
				.unlockedBy("planks", has(ItemTags.PLANKS))
				.save(output, save(SHAPED + "workbench/crafting_table"));
	}

	/**
	 * 生成石料与碎块互转的无序配方
	 *
	 * @param output 配方输出
	 */
	private static void addPieces(RecipeOutput output) {
		// 圆石 -> 2 个圆石碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.COBBLESTONE_PIECE, 2)
				.requires(Items.COBBLESTONE)
				.unlockedBy("stone", has(Items.COBBLESTONE))
				.save(output, save(SHAPELESS + "material/piece/cobblestone_piece"));

		// 2 个圆石碎块 -> 圆石
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.COBBLESTONE)
				.requires(EtItems.COBBLESTONE_PIECE, 2)
				.unlockedBy("piece", has(EtItems.COBBLESTONE_PIECE))
				.save(output, save(SHAPELESS + "material/piece/cobblestone_from_pieces"));

		// 安山岩 -> 2 个安山岩碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.ANDESITE_PIECE, 2)
				.requires(Items.ANDESITE)
				.unlockedBy("stone", has(Items.ANDESITE))
				.save(output, save(SHAPELESS + "material/piece/andesite_piece"));

		// 2 个安山岩碎块 -> 安山岩
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.ANDESITE)
				.requires(EtItems.ANDESITE_PIECE, 2)
				.unlockedBy("piece", has(EtItems.ANDESITE_PIECE))
				.save(output, save(SHAPELESS + "material/piece/andesite_from_pieces"));

		// 玄武岩 -> 2 个玄武岩碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.BASALT_PIECE, 2)
				.requires(Items.BASALT)
				.unlockedBy("stone", has(Items.BASALT))
				.save(output, save(SHAPELESS + "material/piece/basalt_piece"));

		// 2 个玄武岩碎块 -> 玄武岩
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.BASALT)
				.requires(EtItems.BASALT_PIECE, 2)
				.unlockedBy("piece", has(EtItems.BASALT_PIECE))
				.save(output, save(SHAPELESS + "material/piece/basalt_from_pieces"));

		// 闪长岩 -> 2 个闪长岩碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.DIORITE_PIECE, 2)
				.requires(Items.DIORITE)
				.unlockedBy("stone", has(Items.DIORITE))
				.save(output, save(SHAPELESS + "material/piece/diorite_piece"));

		// 2 个闪长岩碎块 -> 闪长岩
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.DIORITE)
				.requires(EtItems.DIORITE_PIECE, 2)
				.unlockedBy("piece", has(EtItems.DIORITE_PIECE))
				.save(output, save(SHAPELESS + "material/piece/diorite_from_pieces"));

		// 花岗岩 -> 2 个花岗岩碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.GRANITE_PIECE, 2)
				.requires(Items.GRANITE)
				.unlockedBy("stone", has(Items.GRANITE))
				.save(output, save(SHAPELESS + "material/piece/granite_piece"));

		// 2 个花岗岩碎块 -> 花岗岩
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.GRANITE)
				.requires(EtItems.GRANITE_PIECE, 2)
				.unlockedBy("piece", has(EtItems.GRANITE_PIECE))
				.save(output, save(SHAPELESS + "material/piece/granite_from_pieces"));

		// 深板岩圆石 -> 2 个深板岩碎块
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EtItems.DEEPSLATE_PIECE, 2)
				.requires(Items.COBBLED_DEEPSLATE)
				.unlockedBy("deepslate", has(Items.COBBLED_DEEPSLATE))
				.save(output, save(SHAPELESS + "material/piece/deepslate_piece"));

		// 2 个深板岩碎块 -> 深板岩圆石
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.COBBLED_DEEPSLATE)
				.requires(EtItems.DEEPSLATE_PIECE, 2)
				.unlockedBy("piece", has(EtItems.DEEPSLATE_PIECE))
				.save(output, save(SHAPELESS + "material/piece/cobbled_deepslate_from_pieces"));
	}

	/**
	 * 生成用燧石小刀切肉片的无序配方
	 *
	 * @param output 配方输出
	 */
	private static void addFood(RecipeOutput output) {
		// 生牛肉 -> 2 片生牛肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.BEEF_SLICE, 2)
				.requires(Items.BEEF)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("beef", has(Items.BEEF))
				.save(output, save(SHAPELESS + "food/slice/beef_slice"));

		// 牛排 -> 2 片熟牛肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.COOKED_BEEF_SLICE, 2)
				.requires(Items.COOKED_BEEF)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("cooked_beef", has(Items.COOKED_BEEF))
				.save(output, save(SHAPELESS + "food/slice/cooked_beef_slice"));

		// 生鸡肉 -> 2 片生鸡肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.CHICKEN_SLICE, 2)
				.requires(Items.CHICKEN)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("chicken", has(Items.CHICKEN))
				.save(output, save(SHAPELESS + "food/slice/chicken_slice"));

		// 熟鸡肉 -> 2 片熟鸡肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.COOKED_CHICKEN_SLICE, 2)
				.requires(Items.COOKED_CHICKEN)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("cooked_chicken", has(Items.COOKED_CHICKEN))
				.save(output, save(SHAPELESS + "food/slice/cooked_chicken_slice"));

		// 生羊肉 -> 2 片生羊肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.MUTTON_SLICE, 2)
				.requires(Items.MUTTON)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("mutton", has(Items.MUTTON))
				.save(output, save(SHAPELESS + "food/slice/mutton_slice"));

		// 熟羊肉 -> 2 片熟羊肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.COOKED_MUTTON_SLICE, 2)
				.requires(Items.COOKED_MUTTON)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("cooked_mutton", has(Items.COOKED_MUTTON))
				.save(output, save(SHAPELESS + "food/slice/cooked_mutton_slice"));

		// 生猪肉 -> 2 片生猪肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.PORKCHOP_SLICE, 2)
				.requires(Items.PORKCHOP)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("porkchop", has(Items.PORKCHOP))
				.save(output, save(SHAPELESS + "food/slice/porkchop_slice"));

		// 熟猪肉 -> 2 片熟猪肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.COOKED_PORKCHOP_SLICE, 2)
				.requires(Items.COOKED_PORKCHOP)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("cooked_porkchop", has(Items.COOKED_PORKCHOP))
				.save(output, save(SHAPELESS + "food/slice/cooked_porkchop_slice"));

		// 生兔肉 -> 2 片生兔肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.RABBIT_SLICE, 2)
				.requires(Items.RABBIT)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("rabbit", has(Items.RABBIT))
				.save(output, save(SHAPELESS + "food/slice/rabbit_slice"));

		// 熟兔肉 -> 2 片熟兔肉
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, EtFoods.COOKED_RABBIT_SLICE, 2)
				.requires(Items.COOKED_RABBIT)
				.requires(EtTools.FLINT_KNIFE)
				.unlockedBy("cooked_rabbit", has(Items.COOKED_RABBIT))
				.save(output, save(SHAPELESS + "food/slice/cooked_rabbit_slice"));
	}

	/**
	 * 生成用斧加工木板的无序配方
	 *
	 * @param output 配方输出
	 */
	private static void addPlanks(RecipeOutput output) {
		// 金合欢原木 -> 2 块金合欢木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.ACACIA_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.ACACIA_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/acacia_planks"));

		// 竹块 -> 2 块竹板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.BAMBOO_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.BAMBOO_BLOCKS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/bamboo_planks"));

		// 白桦原木 -> 2 块白桦木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.BIRCH_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.BIRCH_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/birch_planks"));

		// 樱花原木 -> 2 块樱花木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.CHERRY_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.CHERRY_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/cherry_planks"));

		// 绯红菌柄 -> 2 块绯红木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.CRIMSON_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.CRIMSON_STEMS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/crimson_planks"));

		// 深色橡木原木 -> 2 块深色橡木木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.DARK_OAK_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.DARK_OAK_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/dark_oak_planks"));

		// 丛林原木 -> 2 块丛林木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.JUNGLE_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.JUNGLE_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/jungle_planks"));

		// 红树原木 -> 2 块红树木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.MANGROVE_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.MANGROVE_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/mangrove_planks"));

		// 橡木原木 -> 2 块橡木木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.OAK_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.OAK_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/oak_planks"));

		// 云杉原木 -> 2 块云杉木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.SPRUCE_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.SPRUCE_LOGS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/spruce_planks"));

		// 诡异菌柄 -> 2 块诡异木板
		ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, Items.WARPED_PLANKS, 2)
				.group("planks")
				.requires(ItemTags.WARPED_STEMS)
				.requires(EtItemTags.PLANK_AXES)
				.unlockedBy("axe", has(EtItemTags.PLANK_AXES))
				.save(output, save(SHAPELESS + "material/planks/warped_planks"));
	}
}