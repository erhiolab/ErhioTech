package cn.erhio.erhiotech.common.register.multiblock;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.register.builder.multiblock.MultiblockEntry;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.block.ArchitectureBlocks;
import cn.howxu.mmcr.publicapi.structure.BlockConditions;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WallSide;

import java.util.List;
import java.util.Objects;

public class EtMultiblocks {
	/**
	 * 焦炉砖墙注册项
	 */
	private static final BlockEntry<WallBlock> COKE_OVEN_WALL = Objects.requireNonNull(ArchitectureBlocks.COKE_OVEN_BRICKS.getWall(), "Coke oven bricks has no wall");

	/**
	 * 焦炉
	 */
	public static final MultiblockEntry COKE_OVEN;

	static {
		COKE_OVEN = EtApis.REGISTRATE.multiblock("coke_oven")
				.machine((draft) -> {
					draft.displayNameKey(setName("coke_oven"));
					draft.recipePool(EtApis.loadResource("coke_oven"));
					draft.appearance((appearance) -> {
						appearance.controllerBaseTexture(EtApis.loadMachine("coke_oven/bricks"));
						appearance.controllerIdleOverlayTexture(EtApis.loadMachine("coke_oven/off"));
						appearance.controllerActiveOverlayTexture(EtApis.loadMachine("coke_oven/on"));
					});
					draft.controller((controller) -> {
						controller.frontTexture(EtApis.loadMachine("coke_oven/off"));
					});
				})
				.structure((draft) -> {
					draft.fullStructure((structure) -> {
						structure.ports((builder) -> {
							builder.range("coke_oven_bus", 1, 7);
						});
						structure.pattern((pattern) -> {
							pattern.layer("XXX", "AAA", "BXD", "BED", "FGH")
									.layer("XXX", "A A", "XXX", "I I", "J J")
									.layer("XXX", "ACA", "KXL", "KEL", "MGN")
									.where('X', BlockConditions.block(ArchitectureBlocks.COKE_OVEN_BRICKS.get()))
									.where('A', BlockConditions.any(
											BlockConditions.block(ArchitectureBlocks.COKE_OVEN_BRICKS.get()),
											BlockConditions.port(EtPorts.COKE_OVEN_BUS.getBlockId())
									))
									.where('B', BlockConditions.blockState(wallState(WallSide.TALL, WallSide.NONE, WallSide.TALL, WallSide.NONE, true)))
									.where('D', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.NONE, WallSide.TALL, WallSide.TALL, true)))
									.where('E', BlockConditions.blockState(wallState(WallSide.TALL, WallSide.NONE, WallSide.NONE, WallSide.TALL, false)))
									.where('F', BlockConditions.blockState(wallState(WallSide.LOW, WallSide.NONE, WallSide.LOW, WallSide.NONE, true)))
									.where('G', BlockConditions.blockState(wallState(WallSide.LOW, WallSide.NONE, WallSide.NONE, WallSide.LOW, false)))
									.where('H', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.NONE, WallSide.LOW, WallSide.LOW, true)))
									.where('I', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.TALL, WallSide.TALL, WallSide.NONE, false)))
									.where('J', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.LOW, WallSide.LOW, WallSide.NONE, false)))
									.where('K', BlockConditions.blockState(wallState(WallSide.TALL, WallSide.TALL, WallSide.NONE, WallSide.NONE, true)))
									.where('L', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.TALL, WallSide.NONE, WallSide.TALL, true)))
									.where('M', BlockConditions.blockState(wallState(WallSide.LOW, WallSide.LOW, WallSide.NONE, WallSide.NONE, true)))
									.where('N', BlockConditions.blockState(wallState(WallSide.NONE, WallSide.LOW, WallSide.NONE, WallSide.LOW, true)))
									.controller('C');
						});
					});
				})
				.tab(EtCreativeTabs.MACHINES.getKey())
				.register();
	}

	public static void init() {
	}

	public static List<MultiblockEntry> getAll() {
		return MultiblockEntry.all();
	}

	private static String setName(String name) {
		return "machine.%s.%s".formatted(ErhioTech.MODID, name);
	}

	/**
	 * 构造墙体状态
	 *
	 * @param east  东侧连接
	 * @param north 北侧连接
	 * @param south 南侧连接
	 * @param west  西侧连接
	 * @param up    是否有柱
	 * @return 墙体状态
	 */
	private static BlockState wallState(WallSide east, WallSide north, WallSide south, WallSide west, boolean up) {
		return COKE_OVEN_WALL.get().defaultBlockState()
				.setValue(WallBlock.EAST_WALL, east)
				.setValue(WallBlock.NORTH_WALL, north)
				.setValue(WallBlock.SOUTH_WALL, south)
				.setValue(WallBlock.WEST_WALL, west)
				.setValue(WallBlock.UP, up);
	}
}