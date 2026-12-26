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

/**
 * 物品提示处理
 */
@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class EtTooltipHandler {
	/**
	 * 物品提示回调
	 */
	private static final Map<Item, List<Consumer<TooltipsContext>>> TOOLTIPS = new HashMap();

	/**
	 * 添加物品提示回调
	 *
	 * @param item    物品
	 * @param tooltip 提示回调
	 */
	public static void addTooltip(Item item, Consumer<TooltipsContext> tooltip) {
		TOOLTIPS.computeIfAbsent(item, (key) -> {
			return new ArrayList();
		}).add(tooltip);
	}

	/**
	 * 物品提示事件
	 *
	 * @param event 事件
	 */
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