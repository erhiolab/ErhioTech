package cn.erhio.erhiotech.datagen.worldgen.type;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.register.block.SurfaceBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class EtConfiguredFeatures {
	public static final ResourceKey<ConfiguredFeature<?, ?>> TWIG;
	public static final ResourceKey<ConfiguredFeature<?, ?>> ROCK_FLINT;
	public static final ResourceKey<ConfiguredFeature<?, ?>> LOOSE_STONE;

	static {
		TWIG = create("twig");
		ROCK_FLINT = create("rock_flint");
		LOOSE_STONE = create("loose_stone");
	}

	/**
	 * 生成模组全部地物配置
	 */
	public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
		register(context, TWIG, SurfaceBlocks.TWIG.get());
		register(context, ROCK_FLINT, SurfaceBlocks.ROCK_FLINT.get());
		register(context, LOOSE_STONE, SurfaceBlocks.LOOSE_STONE.get());
	}

	/**
	 * 注册单个地表资源地物
	 */
	private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, Block block) {
		SimpleBlockConfiguration config = new SimpleBlockConfiguration(BlockStateProvider.simple(block));
		context.register(key, new ConfiguredFeature(Feature.SIMPLE_BLOCK, config));
	}

	/**
	 * 生成地物配置的资源键
	 */
	private static ResourceKey<ConfiguredFeature<?, ?>> create(String name) {
		return ResourceKey.create(
				Registries.CONFIGURED_FEATURE,
				EtApis.loadResource(name)
		);
	}
}