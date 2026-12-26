package cn.erhio.erhiotech;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.register.*;
import cn.erhio.erhiotech.common.register.multiblock.EtMultiblocks;
import cn.erhio.erhiotech.common.register.multiblock.EtPorts;
import cn.erhio.erhiotech.config.CommonConfigs;
import guideme.Guide;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLPaths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Erhai_lake
 */
@Mod(ErhioTech.MODID)
public class ErhioTech {
	public static final String MODID = "erhiotech";
	public static final String NAME = "Erhio Tech";
	public static final Logger LOGGER = LogManager.getLogger(NAME);

	public ErhioTech(IEventBus bus, ModContainer container) {
		register(bus);
		registerConfig(container);
		EtApis.REGISTRATE.registerEventListeners(bus);
	}

	private static void register(IEventBus bus) {
		Guide.builder(EtApis.loadResource("guide")).build();
		EtPorts.init();
		EtMultiblocks.init();
		EtBlocks.init();
		EtBlockEntities.init();
		EtItems.init();
		EtRecipeTypes.init();
		EtConditionTypes.init(bus);
		EtCreativeTabs.init(bus);
	}

	private static void registerConfig(ModContainer container) {
		FMLPaths.CONFIGDIR.get().resolve(MODID).toFile().mkdirs();

		container.registerConfig(
				ModConfig.Type.COMMON,
				CommonConfigs.SPEC,
				MODID + "/common.toml"
		);
	}
}