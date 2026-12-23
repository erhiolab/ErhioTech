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

public class EtPlacedFeatures {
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

	public static final ResourceKey<PlacedFeature> TWIG;
	public static final ResourceKey<PlacedFeature> ROCK_FLINT;
	public static final ResourceKey<PlacedFeature> LOOSE_STONE;

	static {
		TWIG = create("twig");
		ROCK_FLINT = create("rock_flint");
		LOOSE_STONE = create("loose_stone");
	}

	/**
	 * 生成模组全部地物摆放配置
	 */
	public static void bootstrap(BootstrapContext<PlacedFeature> context) {
		register(context, TWIG, EtConfiguredFeatures.TWIG, 3);
		register(context, ROCK_FLINT, EtConfiguredFeatures.ROCK_FLINT, 2);
		register(context, LOOSE_STONE, EtConfiguredFeatures.LOOSE_STONE, 4);
	}

	/**
	 * 注册单个地表资源地物摆放
	 */
	private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, int count) {
		context.register(key, new PlacedFeature(context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(feature), placement(count)));
	}

	/**
	 * 生成地表资源地物的摆放修饰器列表
	 */
	private static List<PlacementModifier> placement(int count) {
		BlockPredicate predicate = BlockPredicate.allOf(
				BlockPredicate.matchesBlocks(Blocks.AIR),
				BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), GROUND)
		);
		return List.of(
				CountPlacement.of(count),
				InSquarePlacement.spread(),
				HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),
				BlockPredicateFilter.forPredicate(predicate),
				BiomeFilter.biome()
		);
	}

	/**
	 * 生成地物摆放的资源键
	 */
	private static ResourceKey<PlacedFeature> create(String name) {
		return ResourceKey.create(
				Registries.PLACED_FEATURE,
				EtApis.loadResource(name)
		);
	}
}