package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.ErhioTech;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import top.matcha.material_core.common.material.event.RegisterMaterialEvent;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtMaterials {
	/**
	 * 注册材料
	 * @param event 材料注册事件
	 */
	@SubscribeEvent
	public static void onRegisterMaterials(RegisterMaterialEvent event) {
		event.setNamespace(ErhioTech.MODID);
		event.setCreativeTab(EtCreativeTabs.MAIN.getId());

		// 第 0 阶段只有普通物品, 后续在这里声明具有多种形态的材料.
	}
}