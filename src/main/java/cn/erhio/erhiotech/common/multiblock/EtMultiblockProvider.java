package cn.erhio.erhiotech.common.multiblock;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.common.register.multiblock.EtMultiblocks;
import cn.howxu.mmcr.publicapi.event.RegisterMachineDefinitionsEvent;
import cn.howxu.mmcr.publicapi.event.RegisterMachineStructuresEvent;
import cn.howxu.mmcr.publicapi.registration.MachineDefinitionProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/**
 * 多方块机器注册入口
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class EtMultiblockProvider implements MachineDefinitionProvider {
	/**
	 * 注册机器定义
	 *
	 * @param event 机器定义注册事件
	 */
	@Override
	public void register(RegisterMachineDefinitionsEvent event) {
		EtMultiblocks.getAll().forEach((entry) -> {
			event.registerMachine(entry.getId(), entry::configureMachine);
		});
	}

	/**
	 * 注册机器结构
	 *
	 * @param event 机器结构注册事件
	 */
	@SubscribeEvent
	public static void registerStructures(RegisterMachineStructuresEvent event) {
		EtMultiblocks.getAll().forEach((entry) -> {
			if (entry.getStructure() == null) {
				return;
			}
			event.registerStructure(entry.getId(), entry::configureStructure);
		});
	}
}