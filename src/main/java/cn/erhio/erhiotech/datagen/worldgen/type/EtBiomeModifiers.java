package cn.erhio.erhiotech.datagen.worldgen.type;

import cn.erhio.erhiotech.api.EtApis;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

/**
 * 群系修改器生成器
 */
public class EtBiomeModifiers {
	/**
	 * 向主世界群系添加地表资源的修改器
	 */
	public static final ResourceKey<BiomeModifier> SURFACE_RESOURCES;

	static {
		SURFACE_RESOURCES = addBiomeModifier("surface_resources");
	}

	/**
	 * 创建模组命名空间下的群系修改器注册键
	 *
	 * @param name 群系修改器名称
	 * @return 群系修改器注册键
	 */
	private static ResourceKey<BiomeModifier> addBiomeModifier(String name) {
		return ResourceKey.create(
				NeoForgeRegistries.Keys.BIOME_MODIFIERS,
				EtApis.loadResource(name)
		);
	}

	/**
	 * 在主世界群系的植被装饰阶段加入枯枝, 地表燧石和地表石块
	 *
	 * @param context 群系修改器的注册上下文
	 */
	public static void bootstrap(BootstrapContext<BiomeModifier> context) {
		HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
		HolderGetter<PlacedFeature> features = context.lookup(Registries.PLACED_FEATURE);
		HolderSet<PlacedFeature> surface = HolderSet.direct(List.of(
				features.getOrThrow(EtPlacedFeatures.TWIG),
				features.getOrThrow(EtPlacedFeatures.ROCK_FLINT),
				features.getOrThrow(EtPlacedFeatures.LOOSE_STONE)
		));
		context.register(SURFACE_RESOURCES, new BiomeModifiers.AddFeaturesBiomeModifier(
				biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
				surface,
				GenerationStep.Decoration.VEGETAL_DECORATION
		));
	}
}