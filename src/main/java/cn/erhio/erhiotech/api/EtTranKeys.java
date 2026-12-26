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
			KEY_CATEGORY,
			KEY_JOURNAL;

	public static final String
			JADE_PLUGIN,
			JADE_CAMPFIRE_TIME,
			JADE_DRYING_RACK;

	public static final String
			TOOLTIP_BURN_REMAINING,
			TOOLTIP_BURN_AVAILABLE,
			TOOLTIP_DRYING_SECONDS;

	public static final String
			DRYING_TIME;

	public static final String
			MESSAGE_NEEDS_FUEL;

	public static final String
			JOURNAL_TITLE,
			JOURNAL_SIGNAL,
			JOURNAL_HINT,
			JOURNAL_UPDATED,
			JOURNAL_RESET,
			JOURNAL_UNLOCKED_ALL,
			JOURNAL_GUIDE,
			JOURNAL_CONTROLS;

	static {
		MAIN_TAB = setCreativeTabKey("main");
		TOOLS_TAB = setCreativeTabKey("tools");
		ARCHITECTURE_TAB = setCreativeTabKey("architecture");
		FUNCTIONAL_TAB = setCreativeTabKey("functional");
		MACHINE_TAB = setCreativeTabKey("machines");

		KEY_CATEGORY = String.format("key.categories.%s", ErhioTech.MODID);
		KEY_JOURNAL = langKey("key", "journal");

		JADE_PLUGIN = String.format("config.jade.plugin_%s", ErhioTech.MODID);
		JADE_CAMPFIRE_TIME = String.format("%s.campfire_time", JADE_PLUGIN);
		JADE_DRYING_RACK = String.format("%s.drying_rack", JADE_PLUGIN);

		TOOLTIP_BURN_REMAINING = langKey("tooltip", "burn_remaining");
		TOOLTIP_BURN_AVAILABLE = langKey("tooltip", "burn_available");
		TOOLTIP_DRYING_SECONDS = langKey("tooltip", "drying_seconds");
		DRYING_TIME = langKey("drying", "time");

		MESSAGE_NEEDS_FUEL = langKey("message", "needs_fuel");

		JOURNAL_TITLE = langKey("journal", "title");
		JOURNAL_SIGNAL = langKey("journal", "signal");
		JOURNAL_HINT = langKey("journal", "hint");
		JOURNAL_UPDATED = langKey("journal", "updated");
		JOURNAL_RESET = langKey("journal", "reset");
		JOURNAL_UNLOCKED_ALL = langKey("journal", "unlocked_all");
		JOURNAL_GUIDE = langKey("journal", "guide");
		JOURNAL_CONTROLS = langKey("journal", "controls");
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
	 * 返回工程手记章节的语言键前缀
	 *
	 * @param id 章节标识
	 * @return 章节语言键前缀
	 */
	public static String journalKey(String id) {
		return langKey("journal", id);
	}

	/**
	 * 返回工程手记章节内容的语言键
	 *
	 * @param id     章节标识
	 * @param suffix 内容后缀
	 * @return 章节内容语言键
	 */
	public static String journalKey(String id, String suffix) {
		return String.format("%s.%s", journalKey(id), suffix);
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