package cn.erhio.erhiotech.config.common;

import cn.erhio.erhiotech.config.api.ConfigModule;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RecipeRemoveConfig extends ConfigModule {
	private final ModConfigSpec.ConfigValue<List<? extends String>> modsToRemove;
	private final ModConfigSpec.ConfigValue<List<? extends String>> recipesToRemove;

	/**
	 * 配方移除数据.
	 */
	@Getter
	private final Set<String> modIds = new HashSet<>();

	@Getter
	private final Set<ResourceLocation> recipeIds = new HashSet<>();

	public RecipeRemoveConfig(ModConfigSpec.Builder builder) {
		super(builder, "recipe_remove");

		modsToRemove = builder.defineList(
				"mods_to_remove",
				List.of("example_mod"),
				ConfigModule::validateString
		);

		recipesToRemove = builder.defineList(
				"recipes_to_remove",
				createDefaultRecipes(),
				ConfigModule::validateString
		);
	}

	/**
	 * 更新运行时配置数据.
	 */
	public void reload() {
		modIds.clear();
		recipeIds.clear();

		modIds.addAll(modsToRemove.get());

		for (String id : recipesToRemove.get()) {
			ResourceLocation location = ResourceLocation.tryParse(id);

			if (location != null) {
				recipeIds.add(location);
			}
		}
	}

	private static List<String> createDefaultRecipes() {
		List<String> recipes = new ArrayList<>(List.of(
				// 工作方块
				"minecraft:crafting_table",
				"minecraft:furnace",
				"minecraft:campfire"
		));
		List<String> woodTypes = List.of(
				"acacia",
				"bamboo",
				"birch",
				"cherry",
				"crimson",
				"dark_oak",
				"jungle",
				"mangrove",
				"oak",
				"spruce",
				"warped"
		);
		// 木板
		woodTypes.forEach((type) -> {
			recipes.add("minecraft:" + type + "_planks");
		});
		List<String> toolTypes = List.of(
				"_sword",
				"_pickaxe",
				"_axe",
				"_shovel",
				"_hoe"
		);
		// 工具
		toolTypes.forEach((type) -> {
			recipes.add("minecraft:wooden" + type);
			recipes.add("minecraft:stone" + type);
		});

		return recipes;
	}

	@Override
	protected void addConfigs() {
	}
}