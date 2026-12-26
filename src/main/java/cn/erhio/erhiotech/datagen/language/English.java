package cn.erhio.erhiotech.datagen.language;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.api.client.lang.EnglishLangProvider;
import cn.erhio.erhiotech.api.register.builder.item.ToolType;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.multiblock.EtMultiblocks;
import cn.erhio.erhiotech.common.register.multiblock.EtPorts;
import cn.erhio.erhiotech.tags.EtBlockTags;
import cn.erhio.erhiotech.tags.EtItemTags;

/**
 * 英文语言文件生成器
 */
public class English {
	/**
	 * 添加翻译
	 *
	 * @param provider 英文语言文件生成器
	 */
	public static void addTranslations(EnglishLangProvider provider) {
		// 普通物品和方块的英文名由注册链上的 .lang() 提供
		addMachine(provider);
		addCreativeTab(provider);
		addTag(provider);
		addJade(provider);
		addTooltip(provider);
		addMessage(provider);
		addKnapping(provider);
	}

	/**
	 * 添加多方块机器、控制器和端口名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addMachine(EnglishLangProvider provider) {
		provider.add(EtMultiblocks.COKE_OVEN.getId().toLanguageKey("machine"), "Coke Oven");
		provider.addBlock(EtMultiblocks.COKE_OVEN.getController(), "Coke Oven Controller");
		provider.add(EtPorts.COKE_OVEN_BUS.getBlockId().toLanguageKey("block"), "Coke Oven Item Input Bus");
	}

	/**
	 * 添加创造模式标签页名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addCreativeTab(EnglishLangProvider provider) {
		provider.addCreativeTab(EtCreativeTabs.MAIN, "Erhio Tech");
		provider.addCreativeTab(EtCreativeTabs.TOOLS, "Erhio Tech - Tools");
		provider.addCreativeTab(EtCreativeTabs.ARCHITECTURES, "Erhio Tech - Building Blocks");
		provider.addCreativeTab(EtCreativeTabs.FUNCTIONAL, "Erhio Tech - Functional Blocks");
		provider.addCreativeTab(EtCreativeTabs.MACHINES, "Erhio Tech - Machines");
	}

	/**
	 * 添加方块和物品标签名称
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addTag(EnglishLangProvider provider) {
		provider.add(EtBlockTags.INCORRECT_FOR_FLINT_TOOL, "Blocks Flint Tools Cannot Harvest");
		provider.add(EtItemTags.FLINTS, "Flints");
		provider.add(EtItemTags.HAMMER, "Hammers");
		provider.add(EtItemTags.HIDDEN_FROM_RECIPE_VIEWERS, "Hidden from Recipe Viewers");
		provider.add(EtItemTags.PLANK_AXES, "Axes for Splitting Logs");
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
		provider.add(EtTranKeys.JADE_PLUGIN, "Erhio Tech");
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
		provider.add(EtTranKeys.TOOLTIP_DRYING_SECONDS, "%s s");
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
	 * 添加石器打制界面与 JEI 提示
	 *
	 * @param provider 英文语言文件生成器
	 */
	private static void addKnapping(EnglishLangProvider provider) {
		provider.add(EtTranKeys.langKey("knapping", "title"), "Stone Knapping");
		provider.add(EtTranKeys.langKey("knapping", "left"), "Cells left: %s");
		provider.add(EtTranKeys.langKey("knapping", "tolerance"), "Mistakes left: %s");
		provider.add(EtTranKeys.langKey("knapping", "hint"), "Left-click gray cells from the outside in.");
		provider.add(EtTranKeys.langKey("knapping", "preview"), "First hit uses materials. Leaving breaks the blank.");
		provider.add(EtTranKeys.langKey("knapping", "exit"), "Leaving now will destroy the blank.");
		provider.add(EtTranKeys.langKey("knapping", "shortage"), "Not enough materials or wrong tool.");
		provider.add(EtTranKeys.langKey("knapping", "crack"), "Cracked! Hit gold again and the blank breaks.");
		provider.add(EtTranKeys.langKey("knapping", "broken"), "The blank broke. Strike only the gray cells.");
		provider.add(EtTranKeys.langKey("knapping", "jei"), "Sneak + right-click rock top");
	}
}