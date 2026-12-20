package cn.erhio.erhiotech;

import cn.erhio.erhiotech.common.EngineeringJournal;
import cn.erhio.erhiotech.common.event.PlantDropsEvent;
import cn.erhio.erhiotech.common.event.StoneAgeEvent;
import cn.erhio.erhiotech.common.register.EtBlocks;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.EtMaterials;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/**
 * @author Erhai_lake
 */
@Mod(Erhiotech.MODID)
public class Erhiotech {
    /**
     * Mod ID
     */
    public static final String MODID = "erhiotech";

    /**
     * 注册所有事件总线
     * @param modBus 事件总线
     */
    public Erhiotech(IEventBus modBus) {
        EtBlocks.BLOCKS.register(modBus);
        EtItems.ITEMS.register(modBus);
        EtCreativeTabs.TABS.register(modBus);
        modBus.addListener(EtMaterials::onRegisterMaterials);
        modBus.addListener(EngineeringJournal::register);
        modBus.addListener(EtCreativeTabs::removeWoodenTools);
        NeoForge.EVENT_BUS.addListener(PlantDropsEvent::onBlockDrops);
        NeoForge.EVENT_BUS.addListener(StoneAgeEvent::onRightClickBlock);
        NeoForge.EVENT_BUS.addListener(EngineeringJournal::onLogin);
        NeoForge.EVENT_BUS.addListener(EngineeringJournal::onRespawn);
        NeoForge.EVENT_BUS.addListener(EngineeringJournal::onDimension);
        NeoForge.EVENT_BUS.addListener(EngineeringJournal::onCraft);
    }

    /**
     * 生成资源定位符
     * @param path 路径
     * @return 资源定位符
     */
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
