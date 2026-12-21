package cn.erhio.erhiotech.datagen.language;

import cn.erhio.erhiotech.api.client.lang.ChineseLangProvider;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.block.SurfaceBlocks;
import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.tags.EtItemTags;

public class Chinese {
	public static void addTranslations(ChineseLangProvider provider) {
		addItem(provider);
		addBlock(provider);
		addCreativeTab(provider);
		addTag(provider);
		addKey(provider);
		addJade(provider);
		addTooltip(provider);
		addMessage(provider);
		addJournal(provider);
	}

	/**
	 * 添加物品名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addItem(ChineseLangProvider provider) {
		provider.addItem(EtItems.COBBLESTONE_PIECE, "圆石碎块");
		provider.addItem(EtItems.ANDESITE_PIECE, "安山岩碎块");
		provider.addItem(EtItems.BASALT_PIECE, "玄武岩碎块");
		provider.addItem(EtItems.DIORITE_PIECE, "闪长岩碎块");
		provider.addItem(EtItems.GRANITE_PIECE, "花岗岩碎块");
		provider.addItem(EtItems.DEEPSLATE_PIECE, "深板岩碎块");
		provider.addItem(EtItems.PLANT_FIBER, "植物纤维");
		provider.addItem(EtItems.GRASS_ROPE, "草绳");
		provider.addItem(EtItems.FLINT_FLAKE, "燧石石片");
		provider.addItem(EtItems.FLINT_CHIPS, "燧石碎屑");
		provider.addItem(EtTools.FLINT_KNIFE, "燧石小刀");
		provider.addItem(EtTools.FLINT_AXE, "燧石斧");
		provider.addItem(EtTools.FLINT_PICKAXE, "燧石镐");
		provider.addItem(EtTools.FLINT_SHOVEL, "燧石铲");
		provider.addItem(EtTools.FIRE_DRILL, "钻木取火器");
		provider.addItem(EtFoods.MUTTON_SLICE, "生羊肉片");
		provider.addItem(EtFoods.COOKED_MUTTON_SLICE, "烤羊肉片");
		provider.addItem(EtFoods.BEEF_SLICE, "生牛肉片");
		provider.addItem(EtFoods.COOKED_BEEF_SLICE, "烤牛肉片");
		provider.addItem(EtFoods.PORKCHOP_SLICE, "生猪肉片");
		provider.addItem(EtFoods.COOKED_PORKCHOP_SLICE, "烤猪肉片");
		provider.addItem(EtFoods.CHICKEN_SLICE, "生鸡肉片");
		provider.addItem(EtFoods.COOKED_CHICKEN_SLICE, "烤鸡肉片");
		provider.addItem(EtFoods.RABBIT_SLICE, "生兔肉片");
		provider.addItem(EtFoods.COOKED_RABBIT_SLICE, "烤兔肉片");
	}

	/**
	 * 添加方块名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addBlock(ChineseLangProvider provider) {
		provider.addBlock(SurfaceBlocks.TWIG, "枯枝");
		provider.addBlock(SurfaceBlocks.ROCK_FLINT, "地表燧石");
		provider.addBlock(SurfaceBlocks.LOOSE_STONE, "地表石块");
	}

	/**
	 * 添加创造模式标签页名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addCreativeTab(ChineseLangProvider provider) {
		provider.add("itemGroup.erhiotech.main", "洱海科技");
		provider.add("itemGroup.erhiotech.tools", "ErhioTech - 工具");
	}

	/**
	 * 添加物品标签名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addTag(ChineseLangProvider provider) {
		provider.add(EtItemTags.STONE_PIECES, "石块");
	}

	/**
	 * 添加快捷键名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addKey(ChineseLangProvider provider) {
		provider.add("key.categories.erhiotech", "洱海科技");
		provider.add("key.erhiotech.journal", "打开工程手记");
	}

	/**
	 * 添加 Jade 配置项名称
	 * @param provider 中文语言文件生成器
	 */
	private static void addJade(ChineseLangProvider provider) {
		provider.add("config.jade.plugin_erhiotech", "洱海科技");
		provider.add("config.jade.plugin_erhiotech.campfire_time", "营火燃烧时间");
	}

	/**
	 * 添加方块提示
	 * @param provider 中文语言文件生成器
	 */
	private static void addTooltip(ChineseLangProvider provider) {
		provider.add("tooltip.erhiotech.burn_remaining", "剩余燃烧时间：%s");
		provider.add("tooltip.erhiotech.burn_available", "可燃烧时间：%s");
	}

	/**
	 * 添加状态栏消息
	 * @param provider 中文语言文件生成器
	 */
	private static void addMessage(ChineseLangProvider provider) {
		provider.add("message.erhiotech.needs_fuel", "请先向篝火添加燃料");
	}

	/**
	 * 添加工程手记标题与提示
	 * @param provider 中文语言文件生成器
	 */
	private static void addJournal(ChineseLangProvider provider) {
		provider.add("journal.erhiotech.title", "工程手记");
		provider.add("journal.erhiotech.signal", "「观测站呼叫播种舱。听见的话，请回……」\n耳边只剩风声。掌心沾满了灰。");
		provider.add("journal.erhiotech.hint", "按 %s 或输入 /journal，回想坠落前发生的事。");
		provider.add("journal.erhiotech.updated", "工程手记 · %s 已记录  [%s]");
		provider.add("journal.erhiotech.guide", "现场指引");
		provider.add("journal.erhiotech.controls", "点击目录或 ← → 翻页   ·   滚轮或 ↑ ↓ 阅读   ·   Esc 关闭");

		addChapter(
				provider,
				"landing",
				"序章 · 最后通联",
				"公元 2419 年　轨道观测站\n\n警报响起时，我正在给一台水泵换轴承。扳手还套在螺母上，值班室里所有的屏幕就一起白了。\n\n超高能伽马射线暴。地表的信号一片片熄灭。我们试着调出应急手册，屏幕上只剩一串空目录。\n\n观测站开始掉高度。最后一道指令是把生态播种舱投向那颗已经重新长出森林的行星。舱门合上前，我听见有人问，那里还有人接收吗？\n\n再入时，舷窗外的火从白烧到橙。接着，连那句没说完的呼叫也断了。",
				"醒来时，脸贴着湿土。着陆舱烧没了，口袋里连那把扳手也没有。远处有水声。\n\n我还记得怎么把一束草搓成绳。先试试这个。\n\n打开左侧「第一根绳」。所有指引都可以随时查阅，金色标记代表已经写下的经历。"
		);

		addChapter(
				provider,
				"rope",
				"第一根绳",
				"我把草绳套在手指上使劲拉了拉。没断。观测站里用来捆电缆的结，换成草也一样管用。",
				"空手打短草或高草，每次有 20% 的机会拿到一根植物纤维。攒够三根，在背包的合成格里摆成直角。\n\n顺路右键捡起地上的枯枝和燧石。没有枯枝就空手打树叶，获得木棍的概率是 35%。"
		);

		addChapter(
				provider,
				"flake",
				"石头的刃口",
				"石片划过拇指，我才发现它有多锋利。我把带刃的那一面朝外，搁在膝盖上。",
				"在地表捡燧石，或挖砂砾。手持一块燧石，右键敲击石头、圆石、安山岩、玄武岩、花岗岩、闪长岩或深板岩。\n\n70%　两枚石片\n20%　一枚石片和一份碎屑\n10%　两份碎屑\n\n只有碎屑时换一块燧石再试。做小刀需要一枚石片，做斧头需要两枚。"
		);

		addChapter(
				provider,
				"knife",
				"把刃绑牢",
				"刀柄有点歪。不过以前拔一把草要连根带土，现在轻轻一拉，茎秆便齐刷刷地倒了。",
				"用石片、草绳和木棍做小刀。割草必得 2～3 根纤维。右键原木可剥皮，收取原木仍需斧头。\n\n小刀和牛、猪、羊、鸡或兔肉无序合成，每次切成两片，生熟均可。小刀耐久 25，切一次消耗 1 点。"
		);

		addChapter(
				provider,
				"axe",
				"第一把斧",
				"握着斧头，我下意识地给旁边的人让出挥动的地方。转过身才想起，这里只有我。",
				"先做燧石斧。空手或拿普通物品打碎原木不会掉落木材。镐能采表层石材，铲适合挖泥土、砂砾和黏土。\n\n斧、镐、铲的耐久均为 25。"
		);

		addChapter(
				provider,
				"bench",
				"一张工作台",
				"把工具一件件摆上桌面时，我终于有了落地以来第一个可以叫作“这里”的地方。",
				"任意原木和燧石斧一起合成，得到两块对应木板，斧头扣 1 点耐久。两根原木就够做一张工作台。再留一块木板给钻木取火器。\n\n下图以橡木为例。"
		);

		addChapter(
				provider,
				"camp",
				"留住火种",
				"我在三根木头中间塞进干纤维，特意留了一条通风的缝。风终于能帮上忙了。",
				"两根木棍、一根草绳和一块木板做取火器。工作台上用三根木棍、三根原木和一根植物纤维搭营火。木材可以替换。\n\n营火放下时没有火苗。手持取火器或打火石右键点燃。"
		);

		addChapter(
				provider,
				"first_fire",
				"第一簇火",
				"火星落进草絮里，我趴在地上吹到眼睛发酸。第一簇火苗窜起来时，我对着空气说了句：“观测站，这里收到。”\n\n没有人回答。过了一会儿，木头轻轻响了一声。\n\n明天去河边。那里有黏土，也许能烧个盛水的罐子。",
				"新营火可烧 30 秒。右键添料，最多存 20 分钟。燃尽要先添料再点火。\n\n植物纤维  +15 秒　　木棍  +30 秒\n木板  +45 秒　　原木  +90 秒\n煤炭或木炭  +180 秒\n\n手持生肉片右键放上去，烤 15 秒即可。"
		);
	}

	/**
	 * 添加工程手记章节内容
	 * @param provider 中文语言文件生成器
	 * @param id 章节标识
	 * @param title 章节标题
	 * @param story 章节正文
	 * @param guide 章节指引
	 */
	private static void addChapter(ChineseLangProvider provider, String id, String title, String story, String guide) {
		provider.add("journal.erhiotech." + id + ".title", title);
		provider.add("journal.erhiotech." + id + ".story", story);
		provider.add("journal.erhiotech." + id + ".guide", guide);
	}
}