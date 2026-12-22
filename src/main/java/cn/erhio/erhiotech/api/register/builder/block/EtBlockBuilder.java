package cn.erhio.erhiotech.api.register.builder.block;

import cn.erhio.erhiotech.api.register.builder.item.EtItemBuilder;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.BuilderCallback;
import com.tterrag.registrate.providers.*;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.nullness.*;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class EtBlockBuilder <T extends Block, P> extends BlockBuilder<T, P> {
	protected EtBlockBuilder(
			AbstractRegistrate<?> owner,
			P parent,
			String name,
			BuilderCallback callback,
			NonNullFunction<BlockBehaviour.Properties, T> factory,
			NonNullSupplier<BlockBehaviour.Properties> initialProperties
	) {
		super(owner, parent, name, callback, factory, initialProperties);
	}

	public static <T extends Block, P> EtBlockBuilder<T, P> create(
			AbstractRegistrate<?> owner,
			P parent,
			String name,
			BuilderCallback callback,
			NonNullFunction<BlockBehaviour.Properties, T> factory
	) {
		EtBlockBuilder<T, P> builder = new EtBlockBuilder<>(owner, parent, name, callback, factory, BlockBehaviour.Properties::of);
		builder.defaultBlockstate();
		builder.defaultLoot();
		builder.defaultLang();
		return builder;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> properties(@NotNull NonNullUnaryOperator<BlockBehaviour.Properties> function) {
		super.properties(function);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> initialProperties(@NotNull NonNullSupplier<? extends Block> supplier) {
		super.initialProperties(supplier);
		return this;
	}

	@Override
	@SuppressWarnings({"deprecation", "removal"})
	public @NotNull EtBlockBuilder<T, P> addLayer(@NotNull Supplier<Supplier<RenderType>> layer) {
		super.addLayer(layer);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> simpleItem() {
		return (EtBlockBuilder<T, P>) item().build();
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> color(@NotNull NonNullSupplier<Supplier<BlockColor>> supplier) {
		super.color(supplier);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> defaultBlockstate() {
		super.defaultBlockstate();
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> blockstate(@NotNull NonNullBiConsumer<DataGenContext<Block, T>, RegistrateBlockstateProvider> consumer) {
		super.blockstate(consumer);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> defaultLang() {
		super.defaultLang();
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> lang(@NotNull String name) {
		super.lang(name);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> defaultLoot() {
		super.defaultLoot();
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> loot(@NotNull NonNullBiConsumer<RegistrateBlockLootTables, T> consumer) {
		super.loot(consumer);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> recipe(@NotNull NonNullBiConsumer<DataGenContext<Block, T>, RegistrateRecipeProvider> consumer) {
		super.recipe(consumer);
		return this;
	}

	@Override
	public <I extends Item> @NotNull EtItemBuilder<I, BlockBuilder<T, P>> item(@NotNull NonNullBiFunction<? super T, Item.Properties, ? extends I> factory) {
		return (EtItemBuilder<I, BlockBuilder<T, P>>) super.item(factory);
	}

	@Override
	public @NotNull EtItemBuilder<BlockItem, BlockBuilder<T, P>> item() {
		return (EtItemBuilder<BlockItem, BlockBuilder<T, P>>) super.item();
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> lang(@NotNull NonNullFunction<T, String> function) {
		super.lang(function);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> lang(@NotNull NonNullFunction<T, String> function, @NotNull String name) {
		super.lang(function, name);
		return this;
	}

	@Override
	public @NotNull EtBlockBuilder<T, P> onRegister(@NotNull NonNullConsumer<? super T> cons) {
		super.onRegister(cons);
		return this;
	}

	@Override
	public <OR> @NotNull EtBlockBuilder<T, P> onRegisterAfter(@NotNull ResourceKey<? extends Registry<OR>> registry, @NotNull NonNullConsumer<? super T> consumer) {
		super.onRegisterAfter(registry, consumer);
		return this;
	}

	@Override
	public <D extends RegistrateProvider> @NotNull EtBlockBuilder<T, P> setData(@NotNull ProviderType<? extends D> type, @NotNull NonNullBiConsumer<DataGenContext<Block, T>, D> consumer) {
		super.setData(type, consumer);
		return this;
	}

	@Override
	public <D extends RegistrateProvider> @NotNull EtBlockBuilder<T, P> addMiscData(@NotNull ProviderType<? extends D> type, @NotNull NonNullConsumer<? extends D> consumer) {
		super.addMiscData(type, consumer);
		return this;
	}
}