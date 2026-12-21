package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.register.item.EtFoods;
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
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		ANDESITE_PIECE = EtApis.REGISTRATE.item("andesite_piece", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		BASALT_PIECE = EtApis.REGISTRATE.item("basalt_piece", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		DIORITE_PIECE = EtApis.REGISTRATE.item("diorite_piece", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		GRANITE_PIECE = EtApis.REGISTRATE.item("granite_piece", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		DEEPSLATE_PIECE = EtApis.REGISTRATE.item("deepslate_piece", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		PLANT_FIBER = EtApis.REGISTRATE.item("plant_fiber", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		GRASS_ROPE = EtApis.REGISTRATE.item("grass_rope", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		FLINT_FLAKE = EtApis.REGISTRATE.item("flint_flake", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();

		FLINT_CHIPS = EtApis.REGISTRATE.item("flint_chips", Item::new)
				.tab(EtCreativeTabs.MAIN.getKey())
				.register();
	}

	public static void init() {
		EtFoods.init();
		EtTools.init();
	}
}