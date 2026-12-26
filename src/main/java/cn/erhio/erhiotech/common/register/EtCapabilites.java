package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.ErhioTech;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtCapabilites {
	@SubscribeEvent
	public static void register(RegisterCapabilitiesEvent event) {
		addDryingRack(event);
	}

	private static void addDryingRack(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, EtBlockEntities.DRYING_RACK.get(), (entity, direction) -> {
			return entity.getItemHandler();
		});
	}
}