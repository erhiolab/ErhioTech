package cn.erhio.erhiotech.api.register.builder.recipe;

import cn.erhio.erhiotech.api.register.EtRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class EtRecipeBuilder<T extends Recipe<?>> {
	private final EtRegistrate registrate;
	private final String name;
	private final NonNullSupplier<? extends RecipeSerializer<T>> serializerFactory;

	public EtRecipeBuilder(
			EtRegistrate registrate,
			String name,
			NonNullSupplier<? extends RecipeSerializer<T>> serializerFactory
	) {
		this.registrate = registrate;
		this.name = name;
		this.serializerFactory = serializerFactory;
	}

	public RecipeEntry<T> register() {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(registrate.getModid(), name);

		RegistryEntry<RecipeSerializer<?>, RecipeSerializer<T>> serializer = registrate
				.<RecipeSerializer<?>, RecipeSerializer<T>>generic(name, Registries.RECIPE_SERIALIZER, () -> {
					return serializerFactory.get();
				})
				.register();

		return registrate.recipeType(name, () -> {
			return new RecipeType<>() {
				@Override
				public String toString() {
					return id.toString();
				}
			};
		}, serializer).register();
	}
}