package cn.erhio.erhiotech.common.register.item;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.item.FlintAxeItem;
import cn.erhio.erhiotech.common.item.FlintKnifeItem;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.EtToolTiers;
import cn.erhio.erhiotech.common.register.block.SurfaceBlocks;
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
		FLINT_KNIFE = flintTool("flint_knife", FlintKnifeItem::new, 2.0F, -1.8F);

		FLINT_AXE = flintTool("flint_axe", FlintAxeItem::new, 5.0F, -3.2F);

		FLINT_PICKAXE = flintTool("flint_pickaxe", PickaxeItem::new, 1.0F, -2.8F);

		FLINT_SHOVEL = flintTool("flint_shovel", ShovelItem::new, 1.5F, -3.0F);

		FIRE_DRILL = EtApis.REGISTRATE.item("fire_drill", FlintAndSteelItem::new)
				.properties((properties) -> {
					return properties.durability(8);
				})
				.register();
	}

	/**
	 * 注册燧石工具, 共享采集限制, 耐久和修复材料
	 * @param path 物品路径
	 * @param factory 工具构造函数
	 * @param damage 攻击伤害
	 * @param speed 攻击速度修正
	 * @param <T> 工具类型
	 * @return 工具注册项
	 */
	private static <T extends DiggerItem> ItemEntry<T> flintTool(
			String path,
			BiFunction<Tier, Item.Properties, T> factory,
			float damage,
			float speed
	) {
		return EtApis.REGISTRATE.item(path, (properties) -> {
					return factory.apply(EtToolTiers.FLINT, properties);
				})
				.properties((properties) -> {
					return properties.attributes(DiggerItem.createAttributes(EtToolTiers.FLINT, damage, speed));
				})
				.tab(EtCreativeTabs.TOOLS.getKey())
				.register();
	}

	public static void init() {
		SurfaceBlocks.init();
	}
}