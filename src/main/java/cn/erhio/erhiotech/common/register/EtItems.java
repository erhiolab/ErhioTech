package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;

/**
 * @author Erhai_lake
 */
public class EtItems {
	/**
	 * 圆石碎块
	 */
	public static final ItemEntry<Item> COBBLESTONE_PIECE;

	/**
	 * 安山岩碎块
	 */
	public static final ItemEntry<Item> ANDESITE_PIECE;

	/**
	 * 玄武岩碎块
	 */
	public static final ItemEntry<Item> BASALT_PIECE;

	/**
	 * 闪长岩碎块
	 */
	public static final ItemEntry<Item> DIORITE_PIECE;

	/**
	 * 花岗岩碎块
	 */
	public static final ItemEntry<Item> GRANITE_PIECE;

	/**
	 * 深板岩碎块
	 */
	public static final ItemEntry<Item> DEEPSLATE_PIECE;

	/**
	 * 植物纤维
	 */
	public static final ItemEntry<Item> PLANT_FIBER;

	/**
	 * 草绳
	 */
	public static final ItemEntry<Item> GRASS_ROPE;

	/**
	 * 燧石石片
	 */
	public static final ItemEntry<Item> FLINT_FLAKE;

	/**
	 * 燧石碎屑
	 */
	public static final ItemEntry<Item> FLINT_CHIPS;

	static {
		COBBLESTONE_PIECE = EtApis.REGISTRATE.item("cobblestone_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/cobblestone"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Cobblestone Piece")
				.register();

		ANDESITE_PIECE = EtApis.REGISTRATE.item("andesite_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/andesite"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Andesite Piece")
				.register();

		BASALT_PIECE = EtApis.REGISTRATE.item("basalt_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/basalt_side"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Basalt Piece")
				.register();

		DIORITE_PIECE = EtApis.REGISTRATE.item("diorite_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/diorite"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Diorite Piece")
				.register();

		GRANITE_PIECE = EtApis.REGISTRATE.item("granite_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/granite"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Granite Piece")
				.register();

		DEEPSLATE_PIECE = EtApis.REGISTRATE.item("deepslate_piece", Item::new)
				.model(ItemModelGen.pieceModel("minecraft:block/cobbled_deepslate"))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Deepslate Piece")
				.register();

		PLANT_FIBER = EtApis.REGISTRATE.item("plant_fiber", Item::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Plant Fiber")
				.register();

		GRASS_ROPE = EtApis.REGISTRATE.item("grass_rope", Item::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Grass Rope")
				.register();

		FLINT_FLAKE = EtApis.REGISTRATE.item("flint_flake", Item::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Flint Flake")
				.register();

		FLINT_CHIPS = EtApis.REGISTRATE.item("flint_chips", Item::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Flint Chips")
				.register();
	}

	public static void init() {
		EtFoods.init();
		EtToolHeads.init();
		EtTools.init();
	}
}