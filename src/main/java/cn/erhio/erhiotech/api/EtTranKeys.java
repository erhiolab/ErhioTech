package cn.erhio.erhiotech.api;

import cn.erhio.erhiotech.ErhioTech;

public class EtTranKeys {
	public static final String
			MAIN_TAB,
			TOOLS_TAB,
			ARCHITECTURE_TAB,
			FUNCTIONAL_TAB,
			MACHINE_TAB;

	public static final String
			JADE_PLUGIN,
			JADE_CAMPFIRE_TIME,
			JADE_DRYING_RACK;

	public static final String
			TOOLTIP_BURN_REMAINING,
			TOOLTIP_BURN_AVAILABLE,
			TOOLTIP_DRYING_SECONDS;

	public static final String
			MESSAGE_NEEDS_FUEL;

	static {
		MAIN_TAB = setCreativeTabKey("main");
		TOOLS_TAB = setCreativeTabKey("tools");
		ARCHITECTURE_TAB = setCreativeTabKey("architecture");
		FUNCTIONAL_TAB = setCreativeTabKey("functional");
		MACHINE_TAB = setCreativeTabKey("machines");


		JADE_PLUGIN = String.format("config.jade.plugin_%s", ErhioTech.MODID);
		JADE_CAMPFIRE_TIME = String.format("%s.campfire_time", JADE_PLUGIN);
		JADE_DRYING_RACK = String.format("%s.drying_rack", JADE_PLUGIN);

		TOOLTIP_BURN_REMAINING = langKey("tooltip", "burn_remaining");
		TOOLTIP_BURN_AVAILABLE = langKey("tooltip", "burn_available");
		TOOLTIP_DRYING_SECONDS = langKey("tooltip", "drying_seconds");

		MESSAGE_NEEDS_FUEL = langKey("message", "needs_fuel");
	}

	/**
	 * 返回带模组 id 的类型语言键
	 *
	 * @param type 语言键类型
	 * @param key  语言键路径
	 * @return 完整语言键
	 */
	public static String langKey(String type, String key) {
		return String.format("%s.%s.%s", type, ErhioTech.MODID, key);
	}
	/**
	 * 返回创造模式标签页的语言键
	 *
	 * @param key 标签页标识
	 * @return 标签页语言键
	 */
	private static String setCreativeTabKey(String key) {
		return String.format("itemGroup.%s.%s", ErhioTech.MODID, key);
	}
}