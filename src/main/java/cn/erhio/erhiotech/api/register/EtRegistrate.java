package cn.erhio.erhiotech.api.register;

import cn.erhio.erhiotech.api.register.builder.block.OreBlockBuilder;
import cn.erhio.erhiotech.common.block.ore.OreBlock;
import cn.erhio.erhiotech.common.block.ore.OreType;
import cn.erhio.erhiotech.datagen.DataGenerators;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.util.nullness.NonNullBiFunction;
import net.minecraft.world.level.block.state.BlockBehaviour;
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

	/**
	 * 创建矿石方块构建器
	 *
	 * @param name    矿石名称
	 * @param factory 方块工厂
	 * @return 矿石方块构建器
	 */
	public OreBlockBuilder oreBlock(String name, NonNullBiFunction<BlockBehaviour.Properties, OreType, OreBlock> factory) {
		return entry(name, (callback) -> {
			return new OreBlockBuilder(this, name, callback, factory);
		});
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