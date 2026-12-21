package cn.erhio.erhiotech.common.register.item;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.item.FlintAxeItem;
import cn.erhio.erhiotech.common.item.FlintKnifeItem;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.EtToolTiers;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.*;

import java.util.function.BiFunction;

/**
 * @author Erhai_lake
 */
public class EtTools {
	/**
	 * 燧石小刀
	 */
	public static final ItemEntry<FlintKnifeItem> FLINT_KNIFE;

	/**
	 * 燧石斧
	 */
	public static final ItemEntry<FlintAxeItem> FLINT_AXE;

	/**
	 * 燧石镐
	 */
	public static final ItemEntry<PickaxeItem> FLINT_PICKAXE;

	/**
	 * 燧石铲
	 */
	public static final ItemEntry<ShovelItem> FLINT_SHOVEL;

	/**
	 * 钻木取火器
	 */
	public static final ItemEntry<FlintAndSteelItem> FIRE_DRILL;

	static {
		FLINT_KNIFE = flintTool("flint_knife", FlintKnifeItem::new, 2.0F, -1.8F)
				.lang("Flint Knife")
				.register();

		FLINT_AXE = flintTool("flint_axe", FlintAxeItem::new, 5.0F, -3.2F)
				.lang("Flint Axe")
				.register();

		FLINT_PICKAXE = flintTool("flint_pickaxe", PickaxeItem::new, 1.0F, -2.8F)
				.lang("Flint Pickaxe")
				.register();

		FLINT_SHOVEL = flintTool("flint_shovel", ShovelItem::new, 1.5F, -3.0F)
				.lang("Flint Shovel")
				.register();

		FIRE_DRILL = EtApis.REGISTRATE.item("fire_drill", FlintAndSteelItem::new)
				.model((context, provider) -> {
					provider.generated(context::getEntry, provider.modLoc("item/tool/fire_drill"));
				})
				.properties((properties) -> {
					return properties.durability(8);
				})
				.lang("Fire Drill")
				.register();
	}

	/**
	 * 构建燧石工具, 共享采集限制, 耐久和修复材料
	 *
	 * @param path    物品路径
	 * @param factory 工具构造函数
	 * @param damage  攻击伤害
	 * @param speed   攻击速度修正
	 * @param <T>     工具类型
	 * @return 工具构建器
	 */
	private static <T extends DiggerItem> ItemBuilder<T, ?> flintTool(
			String path,
			BiFunction<Tier, Item.Properties, T> factory,
			float damage,
			float speed
	) {
		return EtApis.REGISTRATE.item(path, (properties) -> {
					return factory.apply(EtToolTiers.FLINT, properties);
				})
				.model((context, provider) -> {
					provider.handheld(context::getEntry, provider.modLoc("item/tool/" + path));
				})
				.properties((properties) -> {
					return properties.attributes(DiggerItem.createAttributes(EtToolTiers.FLINT, damage, speed));
				})
				.tab(EtCreativeTabs.TOOLS.getKey());
	}

	public static void init() {
	}
}
