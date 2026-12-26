package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.register.block.ArchitectureBlocks;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import cn.erhio.erhiotech.common.register.item.EtTools;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * @author Erhai_lake
 */
public class EtCreativeTabs {
	private static final DeferredRegister<CreativeModeTab> TABS;

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab>
			MAIN,
			TOOLS,
			ARCHITECTURES,
			FUNCTIONAL,
			MACHINES;

	static {
		TABS = DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ErhioTech.MODID);

		MAIN = TABS.register("main", () -> {
			return CreativeModeTab.builder()
					.title(Component.translatable(EtTranKeys.MAIN_TAB))
					.icon(Items.FLINT::getDefaultInstance)
					.build();
		});

		TOOLS = TABS.register("tools", () -> {
			return CreativeModeTab.builder()
					.title(Component.translatable(EtTranKeys.TOOLS_TAB))
					.icon(EtTools.FLINT_PICKAXE::asStack)
					.build();
		});

		ARCHITECTURES = TABS.register("architectures", () -> {
			return CreativeModeTab.builder()
					.title(Component.translatable(EtTranKeys.ARCHITECTURE_TAB))
					.icon(ArchitectureBlocks.COKE_OVEN_BRICKS::asStack)
					.build();
		});

		FUNCTIONAL = TABS.register("functional", () -> {
			return CreativeModeTab.builder()
					.title(Component.translatable(EtTranKeys.FUNCTIONAL_TAB))
					.icon(FunctionalBlocks.DRYING_RACK::asStack)
					.build();
		});

		MACHINES = TABS.register("machine", () -> {
			return CreativeModeTab.builder()
					.title(Component.translatable(EtTranKeys.MACHINE_TAB))
					.icon(BuiltInRegistries.ITEM.get(EtApis.loadMMCR("coke_oven_controller"))::getDefaultInstance)
					.build();
		});
	}

	public static void init(IEventBus bus) {
		TABS.register(bus);
	}
}