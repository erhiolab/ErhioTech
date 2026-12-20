package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * @author Erhai_lake
 */
public final class EtCreativeTabs {
    /**
     * 创造模式标签注册器
     */
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Erhiotech.MODID);

    /**
     * 主创造模式标签
     */
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.erhiotech.main"))
                    .icon(Items.FLINT::getDefaultInstance)
                    .displayItems((parameters, output) -> {
                        EtItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
                    })
                    .build()
    );

    /**
     * 从创造模式和搜索页移除原版木质工具
     * @param event 创造模式标签构建事件
     */
    public static void removeWoodenTools(BuildCreativeModeTabContentsEvent event) {
        for (var tool : List.of(Items.WOODEN_AXE, Items.WOODEN_HOE, Items.WOODEN_PICKAXE, Items.WOODEN_SHOVEL, Items.WOODEN_SWORD)) {
            event.remove(tool.getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    /**
     * 私有构造函数
     */
    private EtCreativeTabs() {
    }
}
