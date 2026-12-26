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

/**
 * 地表资源的配置地物生成器
 */
public class EtConfiguredFeatures {

	/**
	 * 枯枝的配置地物注册键
	 */
	public static final ResourceKey<ConfiguredFeature<?, ?>> TWIG;

	/**
	 * 地表燧石的配置地物注册键
	 */
	public static final ResourceKey<ConfiguredFeature<?, ?>> ROCK_FLINT;

	/**
	 * 地表石块的配置地物注册键
	 */
	public static final ResourceKey<ConfiguredFeature<?, ?>> LOOSE_STONE;

	static {
		TWIG = create("twig");
		ROCK_FLINT = create("rock_flint");
		LOOSE_STONE = create("loose_stone");
	}

	/**
	 * 注册枯枝, 地表燧石和地表石块的配置地物
	 *
	 * @param context 配置地物的注册上下文
	 */
	public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
		register(context, TWIG, SurfaceBlocks.TWIG.get());
		register(context, ROCK_FLINT, SurfaceBlocks.ROCK_FLINT.get());
		register(context, LOOSE_STONE, SurfaceBlocks.LOOSE_STONE.get());
	}

	/**
	 * 使用方块的默认状态创建单方块地物
	 *
	 * @param context 配置地物的注册上下文
	 * @param key     地物注册键
	 * @param block   要生成的方块
	 */
	private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, Block block) {
		SimpleBlockConfiguration config = new SimpleBlockConfiguration(BlockStateProvider.simple(block));
		context.register(key, new ConfiguredFeature(Feature.SIMPLE_BLOCK, config));
	}

	/**
	 * 创建模组命名空间下的配置地物注册键
	 *
	 * @param name 地物名称
	 * @return 配置地物注册键
	 */
	private static ResourceKey<ConfiguredFeature<?, ?>> create(String name) {
		return ResourceKey.create(
				Registries.CONFIGURED_FEATURE,
				EtApis.loadResource(name)
		);
	}
}