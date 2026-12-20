package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import top.matcha.material_core.common.material.MaterialDefinition;
import top.matcha.material_core.common.material.event.RegisterMaterialEvent;

/**
 * @author Erhai_lake
 */
public final class EtMaterials {
    /**
     * 材料注册器
     */
    private EtMaterials() {
    }

    /**
     * 注册材料
     * @param event 材料注册事件
     */
    public static void onRegisterMaterials(RegisterMaterialEvent event) {
        // 第 0 阶段只有普通物品, 后续在这里声明具有多种形态的材料.
    }

    /**
     * 注册材料
     * @param event 材料注册事件
     * @param path 材料注册路径
     * @return 注册的材料定义
     */
    private static MaterialDefinition register(RegisterMaterialEvent event, String path) {
        // 事件由多个模组共享, 只为当前材料指定命名空间和标签页.
        return event.register(Erhiotech.id(path).toString()).setCreativeTab(EtCreativeTabs.MAIN.getId());
    }
}
