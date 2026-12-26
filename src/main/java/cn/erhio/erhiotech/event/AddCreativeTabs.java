package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.common.register.multiblock.EtMultiblocks;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/**
 * 添加创造模式物品栏
 */
@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class AddCreativeTabs {
	/**
	 * 把机器控制器加入物品栏
	 *
	 * @param event 物品栏内容构建事件
	 */
	@SubscribeEvent
	public static void onCreativeTabs(BuildCreativeModeTabContentsEvent event) {
		removeVanillaTools(event);
		onMultiblock(event);
	}

	/**
	 * 把控制器加入物品栏
	 *
	 * @param event 事件
	 */
	private static void onMultiblock(BuildCreativeModeTabContentsEvent event) {
		ResourceKey<CreativeModeTab> key = event.getTabKey();

		EtMultiblocks.getAll().forEach((entry) -> {
			if (!key.equals(entry.getTab())) {
				return;
			}
			ItemStack stack = new ItemStack(entry.getController().asItem());
			event.accept(stack, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
		});
	}

	/**
	 * 从创造模式和搜索页移除原版工具
	 *
	 * @param event 事件
	 */
	private static void removeVanillaTools(BuildCreativeModeTabContentsEvent event) {
		for (Item tool : EtTools.HIDDEN_VANILLA_TOOLS) {
			event.remove(
					tool.getDefaultInstance(),
					CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
			);
		}
	}
}