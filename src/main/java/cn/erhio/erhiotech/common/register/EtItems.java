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