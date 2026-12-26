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
		addJade(provider);
		addTooltip(provider);
		addMessage(provider);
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

}