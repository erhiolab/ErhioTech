package cn.erhio.erhiotech.common.register.item;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.api.item.BasicItem;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;

/**
 * @author Erhai_lake
 */
public class EtFoods {
	/**
	 * 生羊肉片
	 */
	public static final ItemEntry<BasicItem> MUTTON_SLICE;

	/**
	 * 烤羊肉片
	 */
	public static final ItemEntry<BasicItem> COOKED_MUTTON_SLICE;

	/**
	 * 生牛肉片
	 */
	public static final ItemEntry<BasicItem> BEEF_SLICE;

	/**
	 * 烤牛肉片
	 */
	public static final ItemEntry<BasicItem> COOKED_BEEF_SLICE;

	/**
	 * 生猪肉片
	 */
	public static final ItemEntry<BasicItem> PORKCHOP_SLICE;

	/**
	 * 烤猪肉片
	 */
	public static final ItemEntry<BasicItem> COOKED_PORKCHOP_SLICE;

	/**
	 * 生鸡肉片
	 */
	public static final ItemEntry<BasicItem> CHICKEN_SLICE;

	/**
	 * 烤鸡肉片
	 */
	public static final ItemEntry<BasicItem> COOKED_CHICKEN_SLICE;

	/**
	 * 生兔肉片
	 */
	public static final ItemEntry<BasicItem> RABBIT_SLICE;

	/**
	 * 烤兔肉片
	 */
	public static final ItemEntry<BasicItem> COOKED_RABBIT_SLICE;

	static {
		MUTTON_SLICE = registerSlice("mutton_slice", Foods.MUTTON)
				.lang("Raw Mutton Slice")
				.register();

		COOKED_MUTTON_SLICE = registerSlice("cooked_mutton_slice", Foods.COOKED_MUTTON)
				.lang("Cooked Mutton Slice")
				.register();

		BEEF_SLICE = registerSlice("beef_slice", Foods.BEEF)
				.lang("Raw Beef Slice")
				.register();

		COOKED_BEEF_SLICE = registerSlice("cooked_beef_slice", Foods.COOKED_BEEF)
				.lang("Cooked Beef Slice")
				.register();

		PORKCHOP_SLICE = registerSlice("porkchop_slice", Foods.PORKCHOP)
				.lang("Raw Pork Slice")
				.register();

		COOKED_PORKCHOP_SLICE = registerSlice("cooked_porkchop_slice", Foods.COOKED_PORKCHOP)
				.lang("Cooked Pork Slice")
				.register();

		CHICKEN_SLICE = registerSlice("chicken_slice", Foods.CHICKEN)
				.lang("Raw Chicken Slice")
				.register();

		COOKED_CHICKEN_SLICE = registerSlice("cooked_chicken_slice", Foods.COOKED_CHICKEN)
				.lang("Cooked Chicken Slice")
				.register();

		RABBIT_SLICE = registerSlice("rabbit_slice", Foods.RABBIT)
				.lang("Raw Rabbit Slice")
				.register();

		COOKED_RABBIT_SLICE = registerSlice("cooked_rabbit_slice", Foods.COOKED_RABBIT)
				.lang("Cooked Rabbit Slice")
				.register();
	}

	/**
	 * 构建肉片, 沿用对应原版食物的食用效果
	 *
	 * @param path 物品路径
	 * @param meat 整块肉的食物属性
	 * @return 肉片构建器
	 */
	private static ItemBuilder<BasicItem, ?> registerSlice(String path, FoodProperties meat) {
		// 饥饿值只接受整数, 向下取整以免切片额外产生食物收益.
		FoodProperties slice = new FoodProperties(
				meat.nutrition() / 2,
				meat.saturation() / 2,
				meat.canAlwaysEat(),
				meat.eatSeconds() / 2,
				meat.usingConvertsTo(),
				meat.effects()
		);

		return EtApis.REGISTRATE.item(path, BasicItem::new)
				.model(ItemModelGen.generated("item/food/" + path))
				.properties((properties) -> {
					return properties.food(slice);
				})
				.tab(EtCreativeTabs.MAIN.getKey());
	}

	public static void init() {
	}
}