package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.ErhioTech;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import top.matcha.material_core.common.material.MaterialDefinition;
import top.matcha.material_core.common.material.MiningLevels;
import top.matcha.material_core.common.material.event.RegisterMaterialEvent;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtMaterials {
	public static MaterialDefinition TIN;

	/**
	 * 注册材料
	 *
	 * @param event 材料注册事件
	 */
	@SubscribeEvent
	public static void onRegisterMaterials(RegisterMaterialEvent event) {
		event.setNamespace(ErhioTech.MODID);
		event.setCreativeTab(EtCreativeTabs.MAIN.getId());

		TIN = event.register("tin", MiningLevels.STONE)
				.color(0xD8D8D8)
				.isMetal()
				.ingot()
				.plate()
				.nugget()
				.block()
				.molten();
	}
}