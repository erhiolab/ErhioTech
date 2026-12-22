package cn.erhio.erhiotech.api.register.builder.item;

import cn.erhio.erhiotech.api.client.tooltip.TooltipsContext;
import cn.erhio.erhiotech.event.handler.EtTooltipHandler;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.builders.BuilderCallback;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.*;
import com.tterrag.registrate.util.CreativeModeTabModifier;
import com.tterrag.registrate.util.nullness.*;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class EtItemBuilder<T extends Item, P> extends ItemBuilder<T, P> {
	protected EtItemBuilder(
			AbstractRegistrate<?> registrate,
			P parent,
			String name,
			BuilderCallback callback,
			NonNullFunction<Item.Properties, T> factory
	) {
		super(registrate, parent, name, callback, factory);
	}

	public static <T extends Item, P> EtItemBuilder<T, P> create(
			AbstractRegistrate<?> registrate,
			P parent,
			String name,
			BuilderCallback callback,
			NonNullFunction<Item.Properties, T> factory
	) {
		return new EtItemBuilder<>(registrate, parent, name, callback, factory);
	}

	@Override
	public @NotNull EtItemBuilder<T, P> properties(@NotNull NonNullUnaryOperator<Item.Properties> properties) {
		super.properties(properties);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> initialProperties(@NotNull NonNullSupplier<Item.Properties> supplier) {
		super.initialProperties(supplier);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> tab(@NotNull ResourceKey<CreativeModeTab> tab, @NotNull Consumer<CreativeModeTabModifier> consumer) {
		super.tab(tab, consumer);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> tab(@NotNull ResourceKey<CreativeModeTab> tab) {
		super.tab(tab);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> removeTab(@NotNull ResourceKey<CreativeModeTab> tab) {
		super.removeTab(tab);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> color(@NotNull NonNullSupplier<Supplier<ItemColor>> supplier) {
		super.color(supplier);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> defaultModel() {
		super.defaultModel();
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> model(@NotNull NonNullBiConsumer<DataGenContext<Item, T>, RegistrateItemModelProvider> cons) {
		super.model(cons);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> defaultLang() {
		super.defaultLang();
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> lang(@NotNull String name) {
		super.lang(name);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> lang(@NotNull NonNullFunction<T, String> func) {
		super.lang(func);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> lang(@NotNull NonNullFunction<T, String> func, @NotNull String name) {
		super.lang(func, name);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> recipe(@NotNull NonNullBiConsumer<DataGenContext<Item, T>, RegistrateRecipeProvider> cons) {
		super.recipe(cons);
		return this;
	}

	@Override
	public @NotNull EtItemBuilder<T, P> onRegister(@NotNull NonNullConsumer<? super T> cons) {
		super.onRegister(cons);
		return this;
	}

	@Override
	public @NotNull <OR> EtItemBuilder<T, P> onRegisterAfter(@NotNull ResourceKey<? extends Registry<OR>> registry, @NotNull NonNullConsumer<? super T> cons) {
		super.onRegisterAfter(registry, cons);
		return this;
	}

	@Override
	public @NotNull <D extends RegistrateProvider> EtItemBuilder<T, P> setData(@NotNull ProviderType<? extends D> type, @NotNull NonNullBiConsumer<DataGenContext<Item, T>, D> cons) {
		super.setData(type, cons);
		return this;
	}

	@Override
	public @NotNull <D extends RegistrateProvider> EtItemBuilder<T, P> addMiscData(@NotNull ProviderType<? extends D> type, @NotNull NonNullConsumer<? extends D> cons) {
		super.addMiscData(type, cons);
		return this;
	}

	public EtItemBuilder<T, P> tooltip(Consumer<TooltipsContext> tooltip) {
		return onRegister((item) -> {
			EtTooltipHandler.addTooltip(item, tooltip);
		});
	}

	public EtItemBuilder<T, P> tooltip(Component component) {
		return tooltip((context) -> {
			context.add(component);
		});
	}

	public EtItemBuilder<T, P> tooltip(String text) {
		return tooltip((context) -> {
			context.add(text);
		});
	}
}