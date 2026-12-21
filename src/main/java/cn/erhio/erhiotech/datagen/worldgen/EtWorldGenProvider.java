package cn.erhio.erhiotech.datagen.worldgen;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.datagen.worldgen.type.EtBiomeModifiers;
import cn.erhio.erhiotech.datagen.worldgen.type.EtConfiguredFeatures;
import cn.erhio.erhiotech.datagen.worldgen.type.EtPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class EtWorldGenProvider extends DatapackBuiltinEntriesProvider {
	private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
			.add(Registries.CONFIGURED_FEATURE, EtConfiguredFeatures::bootstrap)
			.add(Registries.PLACED_FEATURE, EtPlacedFeatures::bootstrap)
			.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, EtBiomeModifiers::bootstrap);

	public EtWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future, BUILDER, Set.of(ErhioTech.MODID));
	}
}