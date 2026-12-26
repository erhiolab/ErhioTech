package cn.erhio.erhiotech.common.multiblock;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.howxu.mmcr.publicapi.event.RegisterMachineDefinitionsEvent;
import cn.howxu.mmcr.publicapi.event.RegisterMachineStructuresEvent;
import cn.howxu.mmcr.publicapi.registration.MachineDefinitionProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtMultiblockProvider implements MachineDefinitionProvider {
	private static final ResourceLocation COKE_OVEN = EtApis.loadResource("coke_oven");

	@Override
	public void register(RegisterMachineDefinitionsEvent event) {
		event.registerMachine(COKE_OVEN, (draft) -> {
			draft.displayNameKey(setName("coke_oven"));
			draft.recipePool(COKE_OVEN);
			draft.appearance((appearance) -> {
				appearance.controllerBaseTexture(EtApis.loadMachine("coke_oven/bricks"));
				appearance.controllerIdleOverlayTexture(EtApis.loadMachine("coke_oven/off"));
				appearance.controllerActiveOverlayTexture(EtApis.loadMachine("coke_oven/on"));
			});
			draft.controller((controller) -> {
				controller.frontTexture(EtApis.loadMachine("coke_oven/off"));
			});
			draft.build();
		});
	}

	@SubscribeEvent
	public static void registerStructures(RegisterMachineStructuresEvent event) {
		event.registerStructure(COKE_OVEN, (draft) -> {
		});
	}

	private static String setName(String name) {
		return "machine.%s.%s".formatted(ErhioTech.MODID, name);
	}
}