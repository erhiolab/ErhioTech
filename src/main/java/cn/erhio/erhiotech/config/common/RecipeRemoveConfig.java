package cn.erhio.erhiotech.config.common;

import cn.erhio.erhiotech.config.api.ConfigModule;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 按模组 ID 或完整配方 ID 定义配方移除规则
 */
public class RecipeRemoveConfig extends ConfigModule {
	/**
	 * 配置文件中要移除配方的模组 ID 列表
	 */
	private final ModConfigSpec.ConfigValue<List<? extends String>> modsToRemove;

	/**
	 * 配置文件中要单独移除的配方 ID 列表
	 */
	private final ModConfigSpec.ConfigValue<List<? extends String>> recipesToRemove;

	/**
	 * 配方过滤时匹配的命名空间
	 */
	@Getter
	private final Set<String> modIds = new HashSet();

	/**
	 * 已解析且去重的配方 ID
	 */
	@Getter
	private final Set<ResourceLocation> recipeIds = new HashSet();

	/**
	 * 定义要移除的模组配方和单个配方列表
	 *
	 * @param builder 通用配置规格构建器
	 */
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
	 * 从当前配置重建过滤集合, 跳过无效的配方 ID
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

	/**
	 * 收集默认移除的原版配方
	 *
	 * @return 工作台, 熔炉, 营火, 木板及木质和石质工具的配方 ID 列表
	 */
	private static List<String> createDefaultRecipes() {
		List<String> recipes = new ArrayList(List.of(
				// 工作台, 熔炉和营火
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
		// 木剑, 木镐, 木斧, 木铲, 木锄及对应的石质工具
		toolTypes.forEach((type) -> {
			recipes.add("minecraft:wooden" + type);
			recipes.add("minecraft:stone" + type);
		});

		return recipes;
	}

	/**
	 * 配置项由构造器定义, 此处保留为空
	 */
	@Override
	protected void addConfigs() {
	}
}