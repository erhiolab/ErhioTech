package cn.erhio.erhiotech.common.register.item;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.item.BasicItem;
import cn.erhio.erhiotech.api.register.builder.item.ToolType;
import com.tterrag.registrate.util.entry.ItemEntry;

/**
 * @author Erhai_lake
 */
public class EtToolHeads {
	public static final int STONE_COLOR = 0x989892;

	public static final ItemEntry<BasicItem> STONE_HAMMER_HEAD;
	public static final ItemEntry<BasicItem> STONE_AXE_HEAD;
	public static final ItemEntry<BasicItem> STONE_PICKAXE_HEAD;
	public static final ItemEntry<BasicItem> STONE_SHOVEL_HEAD;
	public static final ItemEntry<BasicItem> STONE_HOE_HEAD;
	public static final ItemEntry<BasicItem> STONE_SWORD_HEAD;

	static {
		STONE_HAMMER_HEAD = EtApis.REGISTRATE.toolHead("stone_hammer_head", ToolType.HAMMER)
				.color(STONE_COLOR)
				.lang("Stone Hammer Head")
				.register();

		STONE_AXE_HEAD = EtApis.REGISTRATE.toolHead("stone_axe_head", ToolType.AXE)
				.color(STONE_COLOR)
				.lang("Stone Axe Head")
				.register();

		STONE_PICKAXE_HEAD = EtApis.REGISTRATE.toolHead("stone_pickaxe_head", ToolType.PICKAXE)
				.color(STONE_COLOR)
				.lang("Stone Pickaxe Head")
				.register();

		STONE_SHOVEL_HEAD = EtApis.REGISTRATE.toolHead("stone_shovel_head", ToolType.SHOVEL)
				.color(STONE_COLOR)
				.lang("Stone Shovel Head")
				.register();

		STONE_HOE_HEAD = EtApis.REGISTRATE.toolHead("stone_hoe_head", ToolType.HOE)
				.color(STONE_COLOR)
				.lang("Stone Hoe Head")
				.register();

		STONE_SWORD_HEAD = EtApis.REGISTRATE.toolHead("stone_sword_head", ToolType.SWORD)
				.color(STONE_COLOR)
				.lang("Stone Sword Blade")
				.register();
	}

	public static void init() {
	}
}