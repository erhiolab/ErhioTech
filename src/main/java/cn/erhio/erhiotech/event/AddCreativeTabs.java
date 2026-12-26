package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.register.item.EtTools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class AddCreativeTabs {
	@SubscribeEvent
	public static void onCreativeTabs(BuildCreativeModeTabContentsEvent event) {
		ResourceKey<CreativeModeTab> key = event.getTabKey();
	}

	/**
	 * 从创造模式和搜索页移除原版木质与石质工具
	 *
	 * @param event
	 */
	private static void removeVanillaTools(BuildCreativeModeTabContentsEvent event) {
		for (Item tool : EtTools.HIDDEN_VANILLA_TOOLS) {
			event.remove(tool.getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
		}
	}
}