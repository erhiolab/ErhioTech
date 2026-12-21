package cn.erhio.erhiotech.compat.jade;

import cn.erhio.erhiotech.compat.jade.provider.CampfireTimeProvider;
import net.minecraft.world.level.block.CampfireBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * @author Erhai_lake
 */
@WailaPlugin
public class EtJadePlugin implements IWailaPlugin {
	/**
	 * 注册营火信息提示
	 *
	 * @param registration Jade 客户端注册器
	 */
	@Override
	public void registerClient(IWailaClientRegistration registration) {
		registration.registerBlockComponent(new CampfireTimeProvider(), CampfireBlock.class);
	}
}