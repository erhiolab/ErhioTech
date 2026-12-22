package cn.erhio.erhiotech.api.register;

import cn.erhio.erhiotech.api.register.builder.block.EtBlockBuilder;
import cn.erhio.erhiotech.api.register.builder.block.OreBlockBuilder;
import cn.erhio.erhiotech.api.register.builder.item.EtItemBuilder;
import cn.erhio.erhiotech.common.block.ore.OreBlock;
import cn.erhio.erhiotech.common.block.ore.OreType;
import cn.erhio.erhiotech.datagen.DataGenerators;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.util.nullness.NonNullBiFunction;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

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
	public <T extends Item> @NotNull EtItemBuilder<T, EtRegistrate> item(@NotNull NonNullFunction<Item.Properties, T> factory) {
		return item(self(), factory);
	}

	@Override
	public <T extends Item> @NotNull EtItemBuilder<T, EtRegistrate> item(@NotNull String name, @NotNull NonNullFunction<Item.Properties, T> factory) {
		return item(self(), name, factory);
	}

	@Override
	public <T extends Item, P> @NotNull EtItemBuilder<T, P> item(@NotNull P parent, @NotNull NonNullFunction<Item.Properties, T> factory) {
		return item(parent, currentName(), factory);
	}

	@Override
	public <T extends Item, P> @NotNull EtItemBuilder<T, P> item(@NotNull P parent, @NotNull String name, @NotNull NonNullFunction<Item.Properties, T> factory) {
		return EtItemBuilder.create(this, parent, name, this::accept, factory);
	}

	@Override
	public <T extends Block> @NotNull EtBlockBuilder<T, EtRegistrate> block(@NotNull NonNullFunction<BlockBehaviour.Properties, T> factory) {
		return block(self(), factory);
	}

	@Override
	public <T extends Block> @NotNull EtBlockBuilder<T, EtRegistrate> block(@NotNull String name, @NotNull NonNullFunction<BlockBehaviour.Properties, T> factory) {
		return block(self(), name, factory);
	}

	@Override
	public <T extends Block, P> @NotNull EtBlockBuilder<T, P> block(@NotNull P parent, @NotNull NonNullFunction<BlockBehaviour.Properties, T> factory) {
		return block(parent, currentName(), factory);
	}

	@Override
	public <T extends Block, P> @NotNull EtBlockBuilder<T, P> block(@NotNull P parent, @NotNull String name, @NotNull NonNullFunction<BlockBehaviour.Properties, T> factory) {
		return EtBlockBuilder.create(this, parent, name, this::accept, factory);
	}
}