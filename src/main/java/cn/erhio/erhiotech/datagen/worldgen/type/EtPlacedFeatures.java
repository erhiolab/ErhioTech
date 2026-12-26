package cn.erhio.erhiotech.datagen.worldgen.type;

import cn.erhio.erhiotech.api.EtApis;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

/**
 * 地表资源的放置地物生成器
 */
public class EtPlacedFeatures {
	/**
	 * 可以承托地表资源的方块
	 */
	private static final List<Block> GROUND = List.of(
			Blocks.GRASS_BLOCK,
			Blocks.DIRT,
			Blocks.PODZOL,
			Blocks.COARSE_DIRT,
			Blocks.GRAVEL,
			Blocks.STONE,
			Blocks.SAND,
			Blocks.RED_SAND,
			Blocks.TERRACOTTA,
			Blocks.MYCELIUM,
			Blocks.MUD,
			Blocks.ROOTED_DIRT,
			Blocks.SNOW_BLOCK
	);

	/**
	 * 枯枝的放置地物注册键
	 */
	public static final ResourceKey<PlacedFeature> TWIG;

	/**
	 * 地表燧石的放置地物注册键
	 */
	public static final ResourceKey<PlacedFeature> ROCK_FLINT;

	/**
	 * 地表石块的放置地物注册键
	 */
	public static final ResourceKey<PlacedFeature> LOOSE_STONE;

	static {
		TWIG = create("twig");
		ROCK_FLINT = create("rock_flint");
		LOOSE_STONE = create("loose_stone");
	}

	/**
	 * 注册枯枝, 地表燧石和地表石块的放置地物
	 *
	 * @param context 放置地物的注册上下文
	 */
	public static void bootstrap(BootstrapContext<PlacedFeature> context) {
		register(context, TWIG, EtConfiguredFeatures.TWIG, 3);
		register(context, ROCK_FLINT, EtConfiguredFeatures.ROCK_FLINT, 2);
		register(context, LOOSE_STONE, EtConfiguredFeatures.LOOSE_STONE, 4);
	}

	/**
	 * 为指定的配置地物注册放置规则
	 *
	 * @param context 放置地物的注册上下文
	 * @param key     放置地物注册键
	 * @param feature 对应的配置地物注册键
	 * @param count   每个区块的放置尝试次数
	 */
	private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, int count) {
		context.register(key, new PlacedFeature(context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(feature), placement(count)));
	}

	/**
	 * 在区块内选取地表位置, 仅在合适地面上方的空气中放置
	 *
	 * @param count 每个区块的放置尝试次数
	 * @return 按执行顺序排列的放置修饰器
	 */
	private static List<PlacementModifier> placement(int count) {
		BlockPredicate predicate = BlockPredicate.allOf(
				BlockPredicate.matchesBlocks(Blocks.AIR),
				BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), GROUND)
		);
		return List.of(
				CountPlacement.of(count),
				InSquarePlacement.spread(),
				// 取表面高度时忽略树叶
				HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),
				BlockPredicateFilter.forPredicate(predicate),
				BiomeFilter.biome()
		);
	}

	/**
	 * 创建模组命名空间下的放置地物注册键
	 *
	 * @param name 地物名称
	 * @return 放置地物注册键
	 */
	private static ResourceKey<PlacedFeature> create(String name) {
		return ResourceKey.create(
				Registries.PLACED_FEATURE,
				EtApis.loadResource(name)
		);
	}
}