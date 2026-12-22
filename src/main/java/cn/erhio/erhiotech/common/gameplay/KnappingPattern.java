package cn.erhio.erhiotech.common.gameplay;

import cn.erhio.erhiotech.api.register.builder.item.ToolType;
import cn.erhio.erhiotech.common.register.item.EtToolHeads;
import cn.erhio.erhiotech.common.register.item.EtTools;
import com.tterrag.registrate.util.entry.ItemEntry;
import lombok.Getter;
import net.minecraft.world.item.Item;

/**
 * @author Erhai_lake
 */
@Getter
public enum KnappingPattern {
	HAMMER(ToolType.HAMMER, EtToolHeads.STONE_HAMMER_HEAD, EtTools.STONE_HAMMER, 4,
			".......",
			".#####.",
			"#######",
			"#######",
			"#######",
			".#####.",
			"......."),
	AXE(ToolType.AXE, EtToolHeads.STONE_AXE_HEAD, EtTools.STONE_AXE, 3,
			"##.....",
			"####...",
			"######.",
			"#######",
			"######.",
			"####...",
			"##....."),
	PICKAXE(ToolType.PICKAXE, EtToolHeads.STONE_PICKAXE_HEAD, EtTools.STONE_PICKAXE, 3,
			".......",
			"..###..",
			".#####.",
			"#######",
			"##.#.##",
			"#.....#",
			"......."),
	SHOVEL(ToolType.SHOVEL, EtToolHeads.STONE_SHOVEL_HEAD, EtTools.STONE_SHOVEL, 2,
			"..###..",
			"..###..",
			".#####.",
			".#####.",
			".#####.",
			"..###..",
			"...#..."),
	HOE(ToolType.HOE, EtToolHeads.STONE_HOE_HEAD, EtTools.STONE_HOE, 2,
			".......",
			".#####.",
			"######.",
			"##..##.",
			"##.....",
			"#......",
			"......."),
	SWORD(ToolType.SWORD, EtToolHeads.STONE_SWORD_HEAD, EtTools.STONE_SWORD, 3,
			"...#...",
			"..###..",
			"..###..",
			"..###..",
			"..###..",
			".#####.",
			"...#...");

	public static final int SIZE = 7;
	public static final int CELLS = SIZE * SIZE;
	public static final long BLANK = (1L << CELLS) - 1;

	private final ToolType type;
	private final ItemEntry<? extends Item> output;
	private final ItemEntry<? extends Item> tool;
	private final int cost;
	private final long outline;

	// 从左上角开始按行编码, 每个格子占一位
	KnappingPattern(ToolType type, ItemEntry<? extends Item> output, ItemEntry<? extends Item> tool, int cost, String... rows) {
		this.type = type;
		this.tool = tool;
		this.output = output;
		this.cost = cost;
		long mask = 0;
		String shape = String.join("", rows);
		for (int index = 0; index < shape.length(); index++) {
			if (shape.charAt(index) == '#') {
				mask |= 1L << index;
			}
		}
		outline = mask;
	}

	// 装配配方与手记共用同一个路径
	public String assemblyPath() {
		return "crafting/shaped/tools/stone/" + type.getPath();
	}

	// 只允许从四边或相邻缺口落锤
	public static boolean exposed(long mask, int index) {
		long bit = 1L << index;
		if ((mask & bit) == 0) {
			return false;
		}
		if (index < SIZE || index >= CELLS - SIZE || index % SIZE == 0 || index % SIZE == SIZE - 1) {
			return true;
		}
		long adjacent = (bit << 1) | (bit >> 1) | (bit << SIZE) | (bit >> SIZE);
		return (mask & adjacent) != adjacent;
	}
}