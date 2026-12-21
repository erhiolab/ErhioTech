package cn.erhio.erhiotech.common.register;

import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.List;

import static cn.erhio.erhiotech.common.register.EtRegistrate.REGISTRATE;

/**
 * @author Erhai_lake
 */
public final class EtCreativeTabs {
    /**
     * 主创造模式标签
     */
    public static final RegistryEntry<CreativeModeTab, CreativeModeTab> MAIN = REGISTRATE
            .defaultCreativeTab("main", tab -> tab.icon(Items.FLINT::getDefaultInstance))
            .register();

    /**
     * 注册创造模式标签内容调整事件
     * @param modBus 模组事件总线
     */
    static void register(IEventBus modBus) {
        modBus.addListener(EtCreativeTabs::removeWoodenTools);
    }

    /**
     * 从创造模式和搜索页移除原版木质工具
     * @param event 创造模式标签构建事件
     */
    private static void removeWoodenTools(BuildCreativeModeTabContentsEvent event) {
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
