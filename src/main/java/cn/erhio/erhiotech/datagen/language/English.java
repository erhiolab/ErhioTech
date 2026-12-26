package cn.erhio.erhiotech.datagen.language;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.api.client.lang.EnglishLangProvider;
import cn.erhio.erhiotech.api.register.builder.item.ToolType;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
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
		provider.add(EtTranKeys.DRYING_TIME, "Drying time: %ss");
		provider.add(EtTranKeys.langKey("knapping", "title"), "Stone Knapping");
		provider.add(EtTranKeys.langKey("knapping", "left"), "Cells left: %s");
		provider.add(EtTranKeys.langKey("knapping", "tolerance"), "Mistakes left: %s");
		provider.add(EtTranKeys.langKey("knapping", "hint"), "Chip grey edges inward. Keep the gold cells.");
		provider.add(EtTranKeys.langKey("knapping", "preview"), "Choose a pattern. First hit pays. Esc forfeits the blank.");
		provider.add(EtTranKeys.langKey("knapping", "exit"), "Leaving now forfeits the blank.");
		provider.add(EtTranKeys.langKey("knapping", "shortage"), "Check tool and materials. Try another shape.");
		provider.add(EtTranKeys.langKey("knapping", "crack"), "Cracked! Another hit on gold breaks the blank.");
		provider.add(EtTranKeys.langKey("knapping", "broken"), "Blank shattered. Strike outside the gold outline.");
		provider.add(EtTranKeys.langKey("knapping", "jei"), "Sneak + use on a rock top");
	}

	/**
	 * 添加创造模式标签页名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addCreativeTab(EnglishLangProvider provider) {
		provider.addCreativeTab(EtCreativeTabs.MAIN, "Erhio Tech");
		provider.addCreativeTab(EtCreativeTabs.TOOLS, "Erhio Tech - Tools");
		provider.addCreativeTab(EtCreativeTabs.ARCHITECTURES, "Erhio Tech - Architectures");
		provider.addCreativeTab(EtCreativeTabs.FUNCTIONAL, "Erhio Tech - Functional");
		provider.addCreativeTab(EtCreativeTabs.MACHINES, "Erhio Tech - Machines");
	}

	/**
	 * 添加物品标签名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addTag(EnglishLangProvider provider) {
		provider.add(EtItemTags.PLANK_AXES, "Plank Axes");
		provider.add(EtItemTags.TOOL_HEADS, "Tool Heads");
		provider.add(ToolType.HAMMER.getHeadTag(), "Hammer Heads");
		provider.add(ToolType.AXE.getHeadTag(), "Axe Heads");
		provider.add(ToolType.PICKAXE.getHeadTag(), "Pickaxe Heads");
		provider.add(ToolType.SHOVEL.getHeadTag(), "Shovel Heads");
		provider.add(ToolType.HOE.getHeadTag(), "Hoe Heads");
		provider.add(ToolType.SWORD.getHeadTag(), "Sword Blades");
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
		provider.add(EtTranKeys.JADE_DRYING_RACK, "Drying Rack");
	}

	/**
	 * 添加方块提示
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addTooltip(EnglishLangProvider provider) {
		provider.add(EtTranKeys.TOOLTIP_BURN_REMAINING, "Burn time remaining: %s");
		provider.add(EtTranKeys.TOOLTIP_BURN_AVAILABLE, "Available burn time: %s");
		provider.add(EtTranKeys.TOOLTIP_DRYING_SECONDS, "%ss");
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
		addChapter(provider, "stone", "River stones",
				"A white vein ran around a river stone. One tap split it in half.\n\nThree strikes took just a corner off the grey one beside it. It knocked against my knee all the way back to camp.",
				"Pick up loose stones or mine with a flint pickaxe. Mix pieces of cobblestone, andesite, basalt, diorite, granite or deepslate.\n\nGather 4 pieces and 1 flint flake. See Thick edge for the hammer head.");
		addChapter(provider, "knapping", "Thick edge",
				"I kept chasing the edge. By the time I remembered the haft I had a thin flake again.\n\nI drew a charcoal line on the next stone and laid it flat on a boulder. I worked inward and stopped at the line. That left just enough back for two turns of rope.",
				"Sneak and use a flint flake or stone hammer on top of stone or cobblestone. Choose a head. Click exposed grey cells from the outside in. Keep the gold. Counts show pieces needed.\n\nFirst hit spends the pieces and 1 flake or 1 hammer durability. Leaving forfeits the blank. A flake allows no mistakes, a hammer allows one.");
		addChapter(provider, "hammer", "Hafting",
				"The knot left a white mark on my palm. I retied it on the far side of the handle.\n\nA dozen strikes later it still felt steady. Now I know why the quartermaster always asked which hand I used.",
				"Bind a stone hammer head to two sticks with grass rope at the workbench. The hammer lasts 100 uses. The first misplaced blow only cracks the blank. Swap in an axe, pickaxe, shovel or hoe head, or a sword blade, to assemble the other stone tools.");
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
				"Craft any log with a flint or stone axe for 2 matching planks (-1 axe durability). Put two flints above a log and a plank in the 2x2 grid. Save the spare plank for the drill.\n\nOak shown below."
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