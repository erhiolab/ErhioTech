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
import cn.erhio.erhiotech.common.register.multiblock.EtMultiblocks;
import cn.erhio.erhiotech.common.register.multiblock.EtPorts;
import cn.erhio.erhiotech.tags.EtBlockTags;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.tterrag.registrate.util.entry.BlockEntry;
import org.jetbrains.annotations.Nullable;

/**
 * 中文语言文件生成器
 */
public class Chinese {
	/**
	 * 添加翻译
	 *
	 * @param provider 中文语言文件生成器
	 */
	public static void addTranslations(ChineseLangProvider provider) {
		addItem(provider);
		addBlock(provider);
		addMachine(provider);
		addCreativeTab(provider);
		addTag(provider);
		addJade(provider);
		addTooltip(provider);
		addMessage(provider);
		addKnapping(provider);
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
	 * 添加多方块机器、控制器和端口名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addMachine(ChineseLangProvider provider) {
		provider.add(EtMultiblocks.COKE_OVEN.getId().toLanguageKey("machine"), "焦炉");
		provider.addBlock(EtMultiblocks.COKE_OVEN.getController(), "焦炉控制器");
		provider.add(EtPorts.COKE_OVEN_BUS.getBlockId().toLanguageKey("block"), "焦炉物品输入总线");
	}

	/**
	 * 添加创造模式标签页名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addCreativeTab(ChineseLangProvider provider) {
		provider.addCreativeTab(EtCreativeTabs.MAIN, "洱海科技");
		provider.addCreativeTab(EtCreativeTabs.TOOLS, "洱海科技 - 工具");
		provider.addCreativeTab(EtCreativeTabs.ARCHITECTURES, "洱海科技 - 建筑方块");
		provider.addCreativeTab(EtCreativeTabs.FUNCTIONAL, "洱海科技 - 功能方块");
		provider.addCreativeTab(EtCreativeTabs.MACHINES, "洱海科技 - 机器");
	}

	/**
	 * 添加方块和物品标签名称
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addTag(ChineseLangProvider provider) {
		provider.add(EtBlockTags.INCORRECT_FOR_FLINT_TOOL, "燧石工具无法采集的方块");
		provider.add(EtItemTags.FLINTS, "燧石");
		provider.add(EtItemTags.HAMMER, "锤");
		provider.add(EtItemTags.HIDDEN_FROM_RECIPE_VIEWERS, "配方查看器中隐藏的物品");
		provider.add(EtItemTags.PLANK_AXES, "劈板用斧");
		provider.add(EtItemTags.TOOL_HEADS, "工具头");
		provider.add(ToolType.HAMMER.getHeadTag(), "锤头");
		provider.add(ToolType.AXE.getHeadTag(), "斧头");
		provider.add(ToolType.PICKAXE.getHeadTag(), "镐头");
		provider.add(ToolType.SHOVEL.getHeadTag(), "铲头");
		provider.add(ToolType.HOE.getHeadTag(), "锄头");
		provider.add(ToolType.SWORD.getHeadTag(), "剑刃");
		provider.add(EtItemTags.STONE_PIECES, "岩石碎块");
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
		provider.add(EtTranKeys.TOOLTIP_DRYING_SECONDS, "%s 秒");
	}

	/**
	 * 添加状态栏消息
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addMessage(ChineseLangProvider provider) {
		provider.add(EtTranKeys.MESSAGE_NEEDS_FUEL, "请先给营火添加燃料。");
	}

	/**
	 * 添加石器打制界面与 JEI 提示
	 *
	 * @param provider 中文语言文件生成器
	 */
	private static void addKnapping(ChineseLangProvider provider) {
		provider.add(EtTranKeys.langKey("knapping", "title"), "石器打制");
		provider.add(EtTranKeys.langKey("knapping", "left"), "剩余 %s 格");
		provider.add(EtTranKeys.langKey("knapping", "tolerance"), "还可误击 %s 次");
		provider.add(EtTranKeys.langKey("knapping", "hint"), "从外向内左键敲击灰色格子，保留金色区域。");
		provider.add(EtTranKeys.langKey("knapping", "preview"), "首次敲击消耗材料，中途退出会损失石坯。");
		provider.add(EtTranKeys.langKey("knapping", "exit"), "打制中途退出会损失石坯。");
		provider.add(EtTranKeys.langKey("knapping", "shortage"), "材料不足或工具不匹配，请检查背包和主手工具。");
		provider.add(EtTranKeys.langKey("knapping", "crack"), "石坯已开裂！再敲到金色区域就会碎。");
		provider.add(EtTranKeys.langKey("knapping", "broken"), "石坯已破碎。请只敲击灰色格子。");
		provider.add(EtTranKeys.langKey("knapping", "jei"), "手持工具，潜行右击岩石顶面");
	}
}