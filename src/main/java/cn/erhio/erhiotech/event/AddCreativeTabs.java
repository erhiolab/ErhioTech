package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.List;

@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class AddCreativeTabs {
	/**
	 * 从创造模式和搜索页移除原版木质工具
	 *
	 * @param event 创造模式标签构建事件
	 */
	@SubscribeEvent
	public static void removeWoodenTools(BuildCreativeModeTabContentsEvent event) {
		List<? extends Item> woodedTools = List.of(
				Items.WOODEN_AXE,
				Items.WOODEN_HOE,
				Items.WOODEN_PICKAXE,
				Items.WOODEN_SHOVEL,
				Items.WOODEN_SWORD
		);
		woodedTools.stream().map(Item::getDefaultInstance)
				.forEach((instance) -> {
					event.remove(instance, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
				});
	}
}