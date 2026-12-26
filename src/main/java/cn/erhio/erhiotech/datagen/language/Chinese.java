package cn.erhio.erhiotech.datagen.language;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.api.client.lang.ChineseLangProvider;
import cn.erhio.erhiotech.api.register.builder.block.architecture.ArchitectureEntry;
import cn.erhio.erhiotech.api.register.builder.block.ore.OreEntry;
import cn.erhio.erhiotech.api.register.builder.item.ToolType;
import cn.erhio.erhiotech.common.block.ore.OreBlock;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.block.ArchitectureBlocks;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import cn.erhio.erhiotech.common.register.block.OreBlocks;
import cn.erhio.erhiotech.common.register.block.SurfaceBlocks;
import cn.erhio.erhiotech.common.register.item.EtFoods;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.tterrag.registrate.util.entry.BlockEntry;
import org.jetbrains.annotations.Nullable;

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
		provider.add(EtTranKeys.DRYING_TIME, "加工时间：%s秒");
		provider.add(EtTranKeys.langKey("knapping", "title"), "石器打制");
		provider.add(EtTranKeys.langKey("knapping", "left"), "待敲 %s 格");
		provider.add(EtTranKeys.langKey("knapping", "tolerance"), "还可容错 %s 次");
		provider.add(EtTranKeys.langKey("knapping", "hint"), "左键从外向内敲灰格，保留金色轮廓。");
		provider.add(EtTranKeys.langKey("knapping", "preview"), "先选图样，第一击扣料。开工后退出会损失石坯。");
		provider.add(EtTranKeys.langKey("knapping", "exit"), "已开工，退出会损失石坯。");
		provider.add(EtTranKeys.langKey("knapping", "shortage"), "材料不足或手持工具已变。可换图样或退出补料。");
		provider.add(EtTranKeys.langKey("knapping", "crack"), "石坯已开裂！再敲到金色区域就会碎。");
		provider.add(EtTranKeys.langKey("knapping", "broken"), "石坯碎了。下次沿着金色轮廓的外侧敲。");
		provider.add(EtTranKeys.langKey("knapping", "jei"), "持工具潜行右键岩石顶面");
	}

	/**
	 * 添加物品名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addItem(ChineseLangProvider provider) {
		provider.addItem(EtToolHeads.STONE_HAMMER_HEAD, "石锤头");
		provider.addItem(EtToolHeads.STONE_AXE_HEAD, "石斧头");
		provider.addItem(EtToolHeads.STONE_PICKAXE_HEAD, "石镐头");
		provider.addItem(EtToolHeads.STONE_SHOVEL_HEAD, "石铲头");
		provider.addItem(EtToolHeads.STONE_HOE_HEAD, "石锄头");
		provider.addItem(EtToolHeads.STONE_SWORD_HEAD, "石剑刃");
		provider.addItem(EtTools.STONE_HAMMER, "石锤");
		provider.addItem(EtTools.STONE_AXE, "石斧");
		provider.addItem(EtTools.STONE_PICKAXE, "石镐");
		provider.addItem(EtTools.STONE_SHOVEL, "石铲");
		provider.addItem(EtTools.STONE_HOE, "石锄");
		provider.addItem(EtTools.STONE_SWORD, "石剑");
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
		provider.addItem(EtItems.GUIDE_BOOK, "指南书");
	}

	/**
	 * 添加方块名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addBlock(ChineseLangProvider provider) {
		provider.addBlock(SurfaceBlocks.TWIG, "枯枝");
		provider.addBlock(SurfaceBlocks.ROCK_FLINT, "地表燧石");
		provider.addBlock(SurfaceBlocks.LOOSE_STONE, "地表石块");
		provider.addBlock(FunctionalBlocks.DRYING_RACK, "晾晒架");
		addOre(provider, OreBlocks.TIN, "锡");
		addArchitecture(provider, ArchitectureBlocks.COKE_OVEN_BRICKS, "焦炉砖");
	}

	/**
	 * 添加矿石方块名称
	 *
	 * @param provider 中文语言文件生成器
	 * @param entry    矿石注册项
	 * @param name     矿石名称
	 */
	private static void addOre(ChineseLangProvider provider, OreEntry entry, String name) {
		addOreBlock(provider, entry.getStone(), name + "矿石");
		addOreBlock(provider, entry.getDeepslate(), "深板岩" + name + "矿石");
		addOreBlock(provider, entry.getNether(), "下界" + name + "矿石");
		addOreBlock(provider, entry.getEnd(), "末地" + name + "矿石");
	}

	/**
	 * 添加建筑方块名称
	 *
	 * @param provider 中文语言文件生成器
	 * @param entry    建筑方块注册项
	 * @param name     建筑方块名称
	 */
	private static void addArchitecture(ChineseLangProvider provider, ArchitectureEntry<?> entry, String name) {
		addArchitectureBlock(provider, entry.getFull(), name);
		addArchitectureBlock(provider, entry.getSlab(), name + "台阶");
		addArchitectureBlock(provider, entry.getStairs(), name + "楼梯");
		addArchitectureBlock(provider, entry.getWall(), name + "墙");
	}

	/**
	 * 添加单个建筑方块名称
	 *
	 * @param provider 中文语言文件生成器
	 * @param block    建筑方块
	 * @param name     显示名称
	 */
	private static void addArchitectureBlock(ChineseLangProvider provider, @Nullable BlockEntry<?> block, String name) {
		if (block == null) {
			return;
		}

		provider.addBlock(block, name);
	}

	/**
	 * 添加单个矿石方块名称
	 *
	 * @param provider 中文语言文件生成器
	 * @param block    矿石方块
	 * @param name     显示名称
	 */
	private static void addOreBlock(ChineseLangProvider provider, @Nullable BlockEntry<OreBlock> block, String name) {
		if (block == null) {
			return;
		}

		provider.addBlock(block, name);
	}

	/**
	 * 添加创造模式标签页名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addCreativeTab(ChineseLangProvider provider) {
		provider.addCreativeTab(EtCreativeTabs.MAIN, "Erhio Tech");
		provider.addCreativeTab(EtCreativeTabs.TOOLS, "Erhio Tech - 工具");
		provider.addCreativeTab(EtCreativeTabs.ARCHITECTURES, "Erhio Tech - 建筑方块");
		provider.addCreativeTab(EtCreativeTabs.FUNCTIONAL, "Erhio Tech - 功能性");
		provider.addCreativeTab(EtCreativeTabs.MACHINES, "Erhio Tech - 机器");
	}

	/**
	 * 添加物品标签名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addTag(ChineseLangProvider provider) {
		provider.add(EtItemTags.PLANK_AXES, "劈板用斧");
		provider.add(EtItemTags.TOOL_HEADS, "工具头");
		provider.add(ToolType.HAMMER.getHeadTag(), "锤头");
		provider.add(ToolType.AXE.getHeadTag(), "斧头");
		provider.add(ToolType.PICKAXE.getHeadTag(), "镐头");
		provider.add(ToolType.SHOVEL.getHeadTag(), "铲头");
		provider.add(ToolType.HOE.getHeadTag(), "锄头");
		provider.add(ToolType.SWORD.getHeadTag(), "剑刃");
		provider.add(EtItemTags.STONE_PIECES, "石块");
	}

	/**
	 * 添加快捷键名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addKey(ChineseLangProvider provider) {
		provider.add(EtTranKeys.KEY_CATEGORY, "洱海科技");
		provider.add(EtTranKeys.KEY_JOURNAL, "打开工程手记");
	}

	/**
	 * 添加 Jade 配置项名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addJade(ChineseLangProvider provider) {
		provider.add(EtTranKeys.JADE_PLUGIN, "洱海科技");
		provider.add(EtTranKeys.JADE_CAMPFIRE_TIME, "营火燃烧时间");
		provider.add(EtTranKeys.JADE_DRYING_RACK, "晾晒架");
	}

	/**
	 * 添加方块提示
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addTooltip(ChineseLangProvider provider) {
		provider.add(EtTranKeys.TOOLTIP_BURN_REMAINING, "剩余燃烧时间：%s");
		provider.add(EtTranKeys.TOOLTIP_BURN_AVAILABLE, "可燃烧时间：%s");
		provider.add(EtTranKeys.TOOLTIP_DRYING_SECONDS, "%s秒");
	}

	/**
	 * 添加状态栏消息
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addMessage(ChineseLangProvider provider) {
		provider.add(EtTranKeys.MESSAGE_NEEDS_FUEL, "请先向篝火添加燃料");
	}

	/**
	 * 添加工程手记标题与提示
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addJournal(ChineseLangProvider provider) {
		addChapter(provider, "stone", "河滩上的裂纹",
				"河滩上有块石头，腰间绕着一圈白线。我朝白线上敲了一下，它就分成了两半。\n\n旁边那块灰石头挨了三下，只崩掉一个角。我把它揣进兜里。回去的路上，它一下下磕着我的膝盖。",
				"右键拾取地表石块，或用燧石镐采石。圆石、安山岩、玄武岩、闪长岩、花岗岩和深板岩碎块可以混用。\n\n先攒 4 个碎块和 1 枚燧石石片，翻到「留一头厚的」看锤头图样。");
		addChapter(provider, "knapping", "留一头厚的",
				"我差点又把它削成了一枚石片。习惯了追着刃口敲，等想起还得往木柄上绑，手里只剩薄薄一片。\n\n第二块我先用炭灰画了条线。我把它平放在河边的大石头上，沿着外缘一圈圈往里敲。敲到线边就停。背上留出的那截，刚好够草绳绕两圈。",
				"主手拿燧石石片或石锤，潜行右键石头或圆石顶面。选好工具头，从外沿向内左键敲浅灰格，保留金色部分。图标旁是碎块用量。\n\n第一击消耗碎块和 1 枚石片或 1 点锤耐久，之后退出会损失石坯。用石片敲错一次就碎，石锤能容错一次。");
		addChapter(provider, "hammer", "石锤的柄",
				"第一锤下去，掌心被绳结硌出个白印。我解开绳子，把结挪到手背那一侧。\n\n再敲了十几下，手里还稳稳的。以前领工具，库房里那个人总要问一句，左手还是右手。今天才想起他为什么问。",
				"在工作台上，把石锤头和草绳并排放好，锤头下方竖放两根木棍。石锤耐久 100，打制时能承受一次误击。换上斧头、镐头、铲头、锄头或剑刃，就能装配其他石器。");
		provider.add(EtTranKeys.JOURNAL_TITLE, "工程手记");
		provider.add(EtTranKeys.JOURNAL_SIGNAL, "[观测站呼叫播种舱, 收到请回......]\n耳边全是风声, 嘴里一股泥土味.");
		provider.add(EtTranKeys.JOURNAL_HINT, "按 %s 或输入 /erhiotech journal 打开手记.");
		provider.add(EtTranKeys.JOURNAL_UPDATED, "手记已更新: %s [%s]");
		provider.add(EtTranKeys.JOURNAL_RESET, "已重置 %s 名玩家的工程手记进度.");
		provider.add(EtTranKeys.JOURNAL_UNLOCKED_ALL, "已为 %s 名玩家解锁工程手记的全部章节.");
		provider.add(EtTranKeys.JOURNAL_GUIDE, "备忘");
		provider.add(EtTranKeys.JOURNAL_CONTROLS, "点击目录或 <- -> 翻页 | 滚轮或上下键滚动 | Esc 关闭");

		addChapter(
				provider,
				"landing",
				"序章: 掉下来了",
				"2419年, 轨道观测站.\n\n警报响起来的时候我刚给水泵换完轴承, 扳手还卡在螺母上, 值班室所有屏幕一块全白了. 伽马射线暴, 地面信号瞬间掉得干干净净. 我们想调应急手册, 结果服务器只剩几个空文件夹.\n\n轨道开始掉高度, 上面下的最后一道指令是把播种舱投向那颗刚恢复植被的星球. 舱门合上之前, 好像有人在频道里喊了一句底下还有没有活人接收.\n\n再入大气层的时候舷窗外头烧得通红, 没过几秒, 通讯彻底断了.",
				"醒来的时候脸直接埋在湿泥里. 舱体烧得连渣都不剩, 兜里那把扳手也甩丢了. 远处好像有水声.\n\n好歹我还记得怎么拿草搓绳子, 先弄一根凑合用吧.\n\n点左边看 [第一根绳]. 写过的条目会标成金色, 忘了怎么做随时翻回来看."
		);

		addChapter(
				provider,
				"rope",
				"第一根绳",
				"拿草搓出来的绳子意外地结实, 以前在站里捆线缆用的结, 换成野草照样能打.",
				"空手撸短草或高草, 20%概率掉一根植物纤维. 攒够三根, 在背包合成格里摆成直角.\n\n顺道右键捡地上的枯枝和燧石. 找不到枯枝就空手打树叶, 掉木棍的概率是35%."
		);

		addChapter(
				provider,
				"flake",
				"石头的刃口",
				"不小心被石片划了道口子, 挺疼, 不过这也说明够锋利. 拿的时候可得当心点.",
				"地上捡燧石, 或者去挖砂砾. 手里拿着燧石, 右键敲石头, 圆石, 安山岩, 玄武岩, 花岗岩, 闪长岩或者深板岩.\n\n70% 两枚石片\n20% 一枚石片 + 一份碎屑\n10% 两份碎屑\n\n全出碎屑就换一块再敲. 小刀要一枚石片, 斧头要两枚."
		);

		addChapter(
				provider,
				"knife",
				"把刃绑牢",
				"绑出来的刀柄有点歪, 手感一般. 但比光着手薅草强多了, 一拉就能割断.",
				"用石片, 草绳和木棍做把小刀. 拿刀割草必掉 2-3 根纤维. 右键原木能剥皮, 想砍倒原木还是得用斧头.\n\n小刀和生/熟的牛, 猪, 羊, 鸡, 兔肉无序合成, 一次切成两片. 耐久25, 切一次掉1点."
		);

		addChapter(
				provider,
				"axe",
				"第一把斧",
				"轮圆了胳膊砍下第一斧子, 震得虎口发麻. 果然还是干体力活最让人清醒.",
				"赶紧做把燧石斧. 空手或者拿杂物撸原木什么都不会掉. 镐子挖表层石头, 铲子挖泥土, 砂砾和黏土.\n\n斧, 镐, 铲的耐久都是25."
		);

		addChapter(
				provider,
				"bench",
				"一张工作台",
				"把刚凑出来的工具全摊在台面上, 多少有点像个干活的地方了.",
				"任意原木和燧石斧或石斧合成, 出两块对应木板, 斧头掉1点耐久. 在 2×2 合成栏上排放两枚燧石，下排放原木和木板。剩下的一块木板留给钻木取火器。\n\n下图以橡木为例."
		);

		addChapter(
				provider,
				"camp",
				"留住火种",
				"往三根木头底下塞了点干纤维, 留了条进风的缝. 希望待会儿能顺利点着.",
				"两根木棍, 一根草绳和一块木板做取火器. 工作台上用三根木棍, 三根原木和一根植物纤维搭营火, 木材随便换.\n\n放下的时候是灭的, 拿取火器或打火石右键点火."
		);

		addChapter(
				provider,
				"first_fire",
				"第一簇火",
				"趴在地上吹了半天, 眼睛都熏酸了, 火星总算把草絮引着了. 看着火苗窜起来, 顺嘴对着空气说了句收到.\n\n当然没人搭理我. 不过暖和多了. 明天去河边看看, 找点黏土, 说不定能捏个罐子烧水喝.",
				"新营火能烧30秒. 右键添燃料, 最多存20分钟. 烧灭了得先加料再重新点.\n\n植物纤维 +15秒 | 木棍 +30秒\n木板 +45秒 | 原木 +90秒\n煤炭/木炭 +180秒\n\n手里拿生肉片右键放上去, 烤15秒就能吃."
		);
	}

	/**
	 * 添加工程手记章节内容
	 *
	 * @param provider 中文语言文件生成器
	 * @param id       章节标识
	 * @param title    章节标题
	 * @param story    章节正文
	 * @param guide    章节指引
	 */
	private static void addChapter(ChineseLangProvider provider, String id, String title, String story, String guide) {
		provider.add(EtTranKeys.journalKey(id, "title"), title);
		provider.add(EtTranKeys.journalKey(id, "story"), story);
		provider.add(EtTranKeys.journalKey(id, "guide"), guide);
	}
}