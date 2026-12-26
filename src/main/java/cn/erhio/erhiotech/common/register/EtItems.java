package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.api.item.BasicItem;
import cn.erhio.erhiotech.common.item.GuideBookItem;
import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import com.tterrag.registrate.util.entry.ItemEntry;

/**
 * @author Erhai_lake
 */
public class EtItems {
	/**
	 * 指南书
	 */
	public static final ItemEntry<GuideBookItem> GUIDE_BOOK;

	/**
	 * 圆石碎块
	 */
	public static final ItemEntry<BasicItem> COBBLESTONE_PIECE;

	/**
	 * 安山岩碎块
	 */
	public static final ItemEntry<BasicItem> ANDESITE_PIECE;

	/**
	 * 玄武岩碎块
	 */
	public static final ItemEntry<BasicItem> BASALT_PIECE;

	/**
	 * 闪长岩碎块
	 */
	public static final ItemEntry<BasicItem> DIORITE_PIECE;

	/**
	 * 花岗岩碎块
	 */
	public static final ItemEntry<BasicItem> GRANITE_PIECE;

	/**
	 * 深板岩碎块
	 */
	public static final ItemEntry<BasicItem> DEEPSLATE_PIECE;

	/**
	 * 植物纤维
	 */
	public static final ItemEntry<BasicItem> PLANT_FIBER;

	/**
	 * 草绳
	 */
	public static final ItemEntry<BasicItem> GRASS_ROPE;

	/**
	 * 燧石石片
	 */
	public static final ItemEntry<BasicItem> FLINT_FLAKE;

	/**
	 * 燧石碎屑
	 */
	public static final ItemEntry<BasicItem> FLINT_CHIPS;

	static {
		GUIDE_BOOK = EtApis.REGISTRATE.item("guide_book", GuideBookItem::new)
				.model(ItemModelGen.generated(EtApis.loadVanilla("item/book")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Guide Book")
				.register();

		COBBLESTONE_PIECE = EtApis.REGISTRATE.item("cobblestone_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/cobblestone")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Cobblestone Piece")
				.register();

		ANDESITE_PIECE = EtApis.REGISTRATE.item("andesite_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/andesite")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Andesite Piece")
				.register();

		BASALT_PIECE = EtApis.REGISTRATE.item("basalt_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/basalt_side")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Basalt Piece")
				.register();

		DIORITE_PIECE = EtApis.REGISTRATE.item("diorite_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/diorite")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Diorite Piece")
				.register();

		GRANITE_PIECE = EtApis.REGISTRATE.item("granite_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/granite")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Granite Piece")
				.register();

		DEEPSLATE_PIECE = EtApis.REGISTRATE.item("deepslate_piece", BasicItem::new)
				.model(ItemModelGen.pieceModel(EtApis.loadVanilla("block/cobbled_deepslate")))
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Deepslate Piece")
				.register();

		PLANT_FIBER = EtApis.REGISTRATE.item("plant_fiber", BasicItem::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Plant Fiber")
				.register();

		GRASS_ROPE = EtApis.REGISTRATE.item("grass_rope", BasicItem::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Grass Rope")
				.register();

		FLINT_FLAKE = EtApis.REGISTRATE.item("flint_flake", BasicItem::new)
				.model(ItemModelGen.materialModel())
				.tab(EtCreativeTabs.MAIN.getKey())
				.lang("Flint Flake")
				.register();

		FLINT_CHIPS = EtApis.REGISTRATE.item("flint_chips", BasicItem::new)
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