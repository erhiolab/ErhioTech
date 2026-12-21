package cn.erhio.erhiotech.datagen;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.client.lang.ChineseLangProvider;
import cn.erhio.erhiotech.api.client.lang.EnglishLangProvider;
import cn.erhio.erhiotech.datagen.language.Chinese;
import cn.erhio.erhiotech.datagen.language.English;
import cn.erhio.erhiotech.datagen.tags.BlockTagsGen;
import cn.erhio.erhiotech.datagen.tags.FluidTagsGen;
import cn.erhio.erhiotech.datagen.tags.ItemTagsGen;
import com.tterrag.registrate.providers.ProviderType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import top.matcha.material_core.compat.ICheckModLoaded;

import java.util.Objects;

@EventBusSubscriber(modid = ErhioTech.MODID)
public class DataGenerators {
	@SubscribeEvent
	public static void onDatagen(GatherDataEvent event) {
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