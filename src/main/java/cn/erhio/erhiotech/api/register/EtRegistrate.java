package cn.erhio.erhiotech.api.register;

import cn.erhio.erhiotech.datagen.DataGenerators;
import com.tterrag.registrate.AbstractRegistrate;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * @author Erhai_lake
 */
public class EtRegistrate extends AbstractRegistrate<EtRegistrate> {
	/**
	 * 私有构造函数
	 */
	private EtRegistrate(String modId) {
		super(modId);
	}

	public static EtRegistrate create(String modId) {
		return new EtRegistrate(modId);
	}

	@Override
	public EtRegistrate registerEventListeners(IEventBus bus) {
		super.registerEventListeners(bus);
		return this;
	}

	@Override
	protected void onData(GatherDataEvent event) {
		DataGenerators.addRegistrateProviders(event);
		super.onData(event);
	}
}