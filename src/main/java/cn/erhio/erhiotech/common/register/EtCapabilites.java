package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.register.builder.port.PortEntry;
import cn.erhio.erhiotech.common.multiblock.port.EtPortBlockEntity;
import cn.howxu.mmcr.registry.ModBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtCapabilites {
	@SubscribeEvent
	public static void register(RegisterCapabilitiesEvent event) {
		addDryingRack(event);
		addPorts(event);
	}

	private static void addDryingRack(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, EtBlockEntities.DRYING_RACK.get(), (entity, direction) -> {
			return entity.getItemHandler();
		});
	}

	private static void addPorts(RegisterCapabilitiesEvent event) {
		for (PortEntry entry : PortEntry.all()) {
			DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> holder = ModBlockEntities.BES.get(entry.getId());
			if (holder == null) {
				continue;
			}
			event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, holder.get(), (entity, direction) -> {
				if (entity instanceof EtPortBlockEntity port) {
					return port.itemHandler();
				}
				return null;
			});
		}
	}
}