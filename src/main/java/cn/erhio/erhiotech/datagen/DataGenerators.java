package cn.erhio.erhiotech.datagen;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.lang.ChineseLangProvider;
import cn.erhio.erhiotech.api.client.lang.EnglishLangProvider;
import cn.erhio.erhiotech.datagen.language.Chinese;
import cn.erhio.erhiotech.datagen.language.English;
import cn.erhio.erhiotech.datagen.recipe.EtRecipeProvider;
import cn.erhio.erhiotech.datagen.tags.BlockTagsGen;
import cn.erhio.erhiotech.datagen.tags.FluidTagsGen;
import cn.erhio.erhiotech.datagen.tags.ItemTagsGen;
import cn.erhio.erhiotech.datagen.worldgen.EtWorldGenProvider;
import com.tterrag.registrate.providers.ProviderType;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import top.matcha.material_core.compat.ICheckModLoaded;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ErhioTech.MODID)
public class DataGenerators {
	@SubscribeEvent
	public static void onDatagen(GatherDataEvent event) {
		stopKubeJSBackgroundThread();

		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		ExistingFileHelper helper = event.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
		boolean server = event.includeServer();

		if (server) {
			generator.addProvider(server, new EtRecipeProvider(output, provider));
			generator.addProvider(server, new EtWorldGenProvider(output, provider));
		}
	}

	public static void addRegistrateProviders(GatherDataEvent event) {
		Objects.requireNonNull(ChineseLangProvider.TYPE);
		Objects.requireNonNull(EnglishLangProvider.TYPE);

		if (event.includeClient()) {
			EtApis.REGISTRATE.addDataGenerator(ProviderType.LANG, (EnglishLangProvider provider) -> {
				English.addTranslations(provider);
			});
			EtApis.REGISTRATE.addDataGenerator(ChineseLangProvider.TYPE, (ChineseLangProvider provider) -> {
				Chinese.addTranslations(provider);
			});
		}

		if (event.includeServer()) {
			EtApis.REGISTRATE.addDataGenerator(ProviderType.ITEM_TAGS, ItemTagsGen::addItemTags);
			EtApis.REGISTRATE.addDataGenerator(ProviderType.BLOCK_TAGS, BlockTagsGen::addBlockTags);
			EtApis.REGISTRATE.addDataGenerator(ProviderType.FLUID_TAGS, FluidTagsGen::addFluidTags);
		}
	}

	private static void stopKubeJSBackgroundThread() {
		if (!ICheckModLoaded.hasMod("kubejs")) {
			return;
		}
		try {
			Class.forName("dev.latvian.mods.kubejs.script.KubeJSBackgroundThread")
					.getField("running")
					.setBoolean(null, false);
		} catch (Throwable ignored) {
		}
	}
}