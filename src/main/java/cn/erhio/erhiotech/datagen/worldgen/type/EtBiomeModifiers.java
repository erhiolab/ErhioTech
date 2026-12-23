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

public class EtBiomeModifiers {
	public static final ResourceKey<BiomeModifier> SURFACE_RESOURCES;

	static {
		SURFACE_RESOURCES = addBiomeModifier("surface_resources");
	}

	private static ResourceKey<BiomeModifier> addBiomeModifier(String name) {
		return ResourceKey.create(
				NeoForgeRegistries.Keys.BIOME_MODIFIERS,
				EtApis.loadResource(name)
		);
	}

	/**
	 * 生成模组全部群系修改器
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