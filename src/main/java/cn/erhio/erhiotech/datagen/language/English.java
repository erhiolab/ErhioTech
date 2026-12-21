package cn.erhio.erhiotech.datagen.language;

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
	 * @param provider 英文语言文件生成器
	 */
	private static void addCreativeTab(EnglishLangProvider provider) {
		provider.add("itemGroup.erhiotech.main", "ErhioTech");
		provider.add("itemGroup.erhiotech.tools", "ErhioTech - Tools");
	}

	/**
	 * 添加物品标签名称
	 * @param provider 英文语言文件生成器
	 */
	private static void addTag(EnglishLangProvider provider) {
		provider.add(EtItemTags.STONE_PIECES, "Stone Pieces");
	}

	/**
	 * 添加快捷键名称
	 * @param provider 英文语言文件生成器
	 */
	private static void addKey(EnglishLangProvider provider) {
		provider.add("key.categories.erhiotech", "ErhioTech");
		provider.add("key.erhiotech.journal", "Open Engineering Journal");
	}

	/**
	 * 添加 Jade 配置项名称
	 * @param provider 英文语言文件生成器
	 */
	private static void addJade(EnglishLangProvider provider) {
		provider.add("config.jade.plugin_erhiotech", "ErhioTech");
		provider.add("config.jade.plugin_erhiotech.campfire_time", "Campfire Burn Time");
	}

	/**
	 * 添加方块提示
	 * @param provider 英文语言文件生成器
	 */
	private static void addTooltip(EnglishLangProvider provider) {
		provider.add("tooltip.erhiotech.burn_remaining", "Burn time remaining: %s");
		provider.add("tooltip.erhiotech.burn_available", "Available burn time: %s");
	}

	/**
	 * 添加状态栏消息
	 * @param provider 英文语言文件生成器
	 */
	private static void addMessage(EnglishLangProvider provider) {
		provider.add("message.erhiotech.needs_fuel", "Add fuel before relighting the campfire.");
	}

	/**
	 * 添加工程手记标题与提示
	 * @param provider 英文语言文件生成器
	 */
	private static void addJournal(EnglishLangProvider provider) {
		provider.add("journal.erhiotech.title", "Engineering Journal");
		provider.add("journal.erhiotech.signal", "“Station to seed pods. If you can hear us, please res—”\nOnly wind now. Ash on my palms.");
		provider.add("journal.erhiotech.hint", "Press %s or type /journal to recall the descent.");
		provider.add("journal.erhiotech.updated", "Journal updated · %s  [%s]");
		provider.add("journal.erhiotech.guide", "Field guide");
		provider.add("journal.erhiotech.controls", "Click or ← → chapters   ·   Scroll or ↑ ↓ read   ·   Esc close");

		addChapter(
				provider,
				"landing",
				"Last contact",
				"2419  /  Orbital Observatory\n\nI was replacing a pump bearing when the alarm sounded. My wrench was still on the nut when every screen went white.\n\nAn extreme gamma-ray burst. Ground stations went dark one by one. The emergency manual opened to a list of empty folders.\n\nWe were losing altitude. The last order was to launch the ecological seed pods toward the planet where forests had grown back. As the hatch shut, someone asked if anyone down there was listening.\n\nThe fire outside my window cooled from white to orange. Then the radio cut out mid-sentence.",
				"I woke with my cheek against damp earth. The pod had burned up. No wrench in my pocket. Somewhere nearby I could hear running water.\n\nI still remember how to twist grass into rope. Start there.\n\nSelect “First rope”. Read any guide at any time. Gold marks show memories already recorded."
		);

		addChapter(
				provider,
				"rope",
				"First rope",
				"I looped the cord around my fingers and pulled. It held. The knot we used for cable bundles works just as well in grass.",
				"Break short or tall grass with an empty hand for a 20% chance of one fiber. Arrange three fibers in an L in your inventory grid.\n\nRight-click loose twigs and flint to pick them up. No twigs? Punch leaves for a 35% chance of a stick."
		);

		addChapter(
				provider,
				"flake",
				"A sharp edge",
				"The flake nicked my thumb. I laid it on my knee, sharp edge facing away.",
				"Collect loose flint or dig gravel. Use flint on stone, cobblestone, andesite, basalt, granite, diorite or deepslate.\n\n70%   Two flakes\n20%   One flake and one pile of chips\n10%   Two piles of chips\n\nIf you only get chips, try another flint. Save one flake for a knife and two for an axe."
		);

		addChapter(
				provider,
				"knife",
				"A bound blade",
				"The handle sits crooked. But one pull cuts a handful of grass cleanly now, roots still in the ground.",
				"Bind a flake to a stick with rope. Cut grass for 2–3 fibers. Use the knife on logs to strip bark. You still need an axe to harvest wood.\n\nCombine the knife with raw or cooked beef, pork, mutton, chicken or rabbit in any order for two slices. Each cut uses one of 25 durability."
		);

		addChapter(
				provider,
				"axe",
				"First axe",
				"I stepped aside to give the next person room to swing. Then I remembered I was alone.",
				"Make an axe first. Logs broken by hand or with ordinary items yield no wood. Use a pick for surface rock and a shovel for dirt, gravel and clay.\n\nAxe, pick and shovel durability: 25 each."
		);

		addChapter(
				provider,
				"bench",
				"A workbench",
				"I laid my tools out on the bench. For the first time since landing, I had a place to come back to.",
				"Craft any log with a flint axe for two matching planks. Each log costs one durability. Two logs make a bench. Keep one extra plank for the fire drill.\n\nOak is shown below."
		);

		addChapter(
				provider,
				"camp",
				"A hearth",
				"I tucked dry fibers between three logs and left a gap for air. For once the wind was on my side.",
				"Make a drill from two sticks, rope and a plank. At the bench, build a campfire from three sticks, three logs and one fiber. Other wood types work too.\n\nPlaced campfires start unlit. Use the drill or flint and steel to light one."
		);

		addChapter(
				provider,
				"first_fire",
				"First flame",
				"I blew on the ember until my eyes stung. When the first flame rose, I spoke into the dark. “Station, I read you.”\n\nNo answer. After a while a log cracked softly.\n\nTomorrow I will try the riverbank. There might be enough clay for a water jar.",
				"A new fire lasts 30 seconds. Use fuel on it to add time up to 20 minutes. After burnout, refuel before relighting.\n\nFiber +15s   Stick +30s\nPlanks +45s   Log +90s\nCoal or charcoal +180s\n\nUse a raw slice on the fire. It cooks in 15 seconds."
		);
	}

	/**
	 * 添加工程手记章节内容
	 * @param provider 英文语言文件生成器
	 * @param id 章节标识
	 * @param title 章节标题
	 * @param story 章节正文
	 * @param guide 章节指引
	 */
	private static void addChapter(EnglishLangProvider provider, String id, String title, String story, String guide) {
		provider.add("journal.erhiotech." + id + ".title", title);
		provider.add("journal.erhiotech." + id + ".story", story);
		provider.add("journal.erhiotech." + id + ".guide", guide);
	}
}