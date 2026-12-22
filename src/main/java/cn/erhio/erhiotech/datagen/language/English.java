package cn.erhio.erhiotech.datagen.language;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.api.client.lang.EnglishLangProvider;
import cn.erhio.erhiotech.tags.EtItemTags;

public class English {
	public static void addTranslations(EnglishLangProvider provider) {
		addCreativeTab(provider);
		addTag(provider);
		addKey(provider);
		addJade(provider);
		addTooltip(provider);
		addMessage(provider);
		addJournal(provider);
	}

	/**
	 * 添加创造模式标签页名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addCreativeTab(EnglishLangProvider provider) {
		provider.add(EtTranKeys.MAIN_TAB, "Erhio Tech");
		provider.add(EtTranKeys.TOOLS_TAB, "Erhio Tech - Tools");
	}

	/**
	 * 添加物品标签名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addTag(EnglishLangProvider provider) {
		provider.add(EtItemTags.STONE_PIECES, "Stone Pieces");
	}

	/**
	 * 添加快捷键名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addKey(EnglishLangProvider provider) {
		provider.add(EtTranKeys.KEY_CATEGORY, "ErhioTech");
		provider.add(EtTranKeys.KEY_JOURNAL, "Open Engineering Journal");
	}

	/**
	 * 添加 Jade 配置项名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addJade(EnglishLangProvider provider) {
		provider.add(EtTranKeys.JADE_PLUGIN, "ErhioTech");
		provider.add(EtTranKeys.JADE_CAMPFIRE_TIME, "Campfire Burn Time");
	}

	/**
	 * 添加方块提示
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addTooltip(EnglishLangProvider provider) {
		provider.add(EtTranKeys.TOOLTIP_BURN_REMAINING, "Burn time remaining: %s");
		provider.add(EtTranKeys.TOOLTIP_BURN_AVAILABLE, "Available burn time: %s");
	}

	/**
	 * 添加状态栏消息
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addMessage(EnglishLangProvider provider) {
		provider.add(EtTranKeys.MESSAGE_NEEDS_FUEL, "Add fuel before relighting the campfire.");
	}

	/**
	 * 添加工程手记标题与提示
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addJournal(EnglishLangProvider provider) {
		provider.add(EtTranKeys.JOURNAL_TITLE, "Engineering Journal");
		provider.add(EtTranKeys.JOURNAL_SIGNAL, "[Station to pods, anyone copy? ...] Just wind now. Palms covered in ash.");
		provider.add(EtTranKeys.JOURNAL_HINT, "Press %s or type /erhiotech journal to open the log.");
		provider.add(EtTranKeys.JOURNAL_UPDATED, "Log updated: %s [%s]");
		provider.add(EtTranKeys.JOURNAL_RESET, "Engineering Journal progress reset for %s player(s).");
		provider.add(EtTranKeys.JOURNAL_UNLOCKED_ALL, "All Engineering Journal chapters unlocked for %s player(s).");
		provider.add(EtTranKeys.JOURNAL_GUIDE, "Notes");
		provider.add(EtTranKeys.JOURNAL_CONTROLS, "Click or <- -> pages | Scroll or Up/Down | Esc to close");

		addChapter(
				provider,
				"landing",
				"Went down",
				"2419, orbital station.\n\nAlarm went off right as I was swapping a pump bearing. Wrench still on the nut, every screen in the room went flat white. Gamma-ray burst, ground comms died on the spot. Tried pulling the emergency manual, server just showed empty folders.\n\nOrbit started dropping. Final order was firing the seed pods at that greened-up rock below. Right before the hatch sealed, someone asked if anyone down there was even picking it up.\n\nRe-entry turned the glass cherry red, then the line went dead.",
				"Woke up face-down in wet mud. Pod burned to slag, wrench gone from my pocket. Sounds like water somewhere nearby.\n\nAt least I still remember twisting grass into cord. Start with that.\n\nClick [First rope] on the left. Logged entries turn gold so you can check back later."
		);

		addChapter(
				provider,
				"rope",
				"First rope",
				"Grass cord holds better than expected. Same knot we used for cable bundles back on the station still works.",
				"Hit short or tall grass barehanded for a 20% shot at one fiber. Put three in an L shape in your crafting grid.\n\nRight-click loose twigs and flint on the ground. No twigs? Punch leaves, 35% chance for a stick."
		);

		addChapter(
				provider,
				"flake",
				"Sharp edge",
				"Cut my thumb on a flake. Stings, which means it bites. Watch where you set it down.",
				"Pick up flint or dig gravel. Hold flint and right-click stone, cobble, andesite, basalt, granite, diorite, or deepslate.\n\n70% two flakes\n20% one flake + chips\n10% two piles of chips\n\nOnly chips? Swap flint and try again. 1 flake for a knife, 2 for an axe."
		);

		addChapter(
				provider,
				"knife",
				"Bound blade",
				"Crooked grip, feels rough in the hand. Way better than yanking grass out by the roots though.",
				"Tie a flake to a stick with rope for a knife. Grass drops 2-3 fibers with it. Right-click logs to strip bark, still need an axe to fell them.\n\nShapeless craft with raw/cooked beef, pork, mutton, chicken, or rabbit for 2 slices. 25 durability, -1 per cut."
		);

		addChapter(
				provider,
				"axe",
				"First axe",
				"Swung it hard and my palm went numb. Nothing clears your head like real work.",
				"Get a flint axe going. Bare hands or random junk won't drop logs. Pick for surface rock, shovel for dirt, gravel, and clay.\n\nAxe, pick, and shovel all have 25 durability."
		);

		addChapter(
				provider,
				"bench",
				"Workbench",
				"Spread the gear out on the board. Finally looks like somewhere you can actually work.",
				"Craft any log with a flint axe for 2 matching planks (-1 axe durability). 2 logs cover a bench; save 1 extra plank for the fire drill.\n\nOak shown below."
		);

		addChapter(
				provider,
				"camp",
				"Hearth",
				"Stuffed dry fiber between three logs and left an air gap. Hope it catches.",
				"2 sticks + rope + plank = drill. On the bench, 3 sticks + 3 logs + 1 fiber = campfire (any wood works).\n\nStarts unlit. Right-click with drill or flint and steel."
		);

		addChapter(
				provider,
				"first_fire",
				"First flame",
				"Blew on the coal till my eyes burned before the grass caught. Said 'copy' out loud when it flared up.\n\nNobody answered, obviously, just warmer. Check the riverbank tomorrow for clay - might be able to bake a water jar.",
				"Fresh fire runs 30s. Right-click with fuel up to 20m. Dead fire needs fuel before relighting.\n\nFiber +15s | Stick +30s\nPlanks +45s | Log +90s\nCoal/charcoal +180s\n\nPut a raw slice on it, 15s to cook."
		);
	}

	/**
	 * 添加工程手记章节内容
	 *
	 * @param provider 英文语言文件生成器
	 * @param id       章节标识
	 * @param title    章节标题
	 * @param story    章节正文
	 * @param guide    章节指引
	 */
	private static void addChapter(EnglishLangProvider provider, String id, String title, String story, String guide) {
		provider.add(EtTranKeys.journalKey(id, "title"), title);
		provider.add(EtTranKeys.journalKey(id, "story"), story);
		provider.add(EtTranKeys.journalKey(id, "guide"), guide);
	}
}