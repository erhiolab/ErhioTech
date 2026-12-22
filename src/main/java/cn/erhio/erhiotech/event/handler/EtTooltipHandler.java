package cn.erhio.erhiotech.event.handler;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.client.tooltip.TooltipsContext;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class EtTooltipHandler {
	private static final Map<Item, List<Consumer<TooltipsContext>>> TOOLTIPS = new HashMap<>();

	public static void addTooltip(Item item, Consumer<TooltipsContext> tooltip) {
		TOOLTIPS.computeIfAbsent(item, (key) -> {
			return new ArrayList<>();
		}).add(tooltip);
	}

	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		List<Consumer<TooltipsContext>> callbacks = TOOLTIPS.get(event.getItemStack().getItem());
		if (callbacks == null || callbacks.isEmpty()) {
			return;
		}

		TooltipsContext context = new TooltipsContext(
				event.getItemStack(),
				event.getEntity() != null ? event.getEntity().level() : null,
				event.getToolTip(),
				event.getFlags(),
				event.getEntity()
		);

		callbacks.forEach((callback) -> {
			callback.accept(context);
		});
	}
}