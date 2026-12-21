package cn.erhio.erhiotech.config;

import cn.erhio.erhiotech.ErhioTech;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
public class RecipeRemoveConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final String CONFIG_FILE = "recipe_remove.json";

	private List<String> modsToRemove = new ArrayList<>();
	private List<String> recipesToRemove = new ArrayList<>();

	private static RecipeRemoveConfig INSTANCE;

	/**
	 * 配方移除数据
	 */
	@Getter
	private final Set<String> modIds = new HashSet<>();
	@Getter
	private final Set<ResourceLocation> recipeIds = new HashSet<>();

	private RecipeRemoveConfig() {
		// 私有构造函数
	}

	public static RecipeRemoveConfig getInstance() {
		if (INSTANCE == null) {
			INSTANCE = new RecipeRemoveConfig();
			INSTANCE.loadConfig();
		}
		return INSTANCE;
	}

	public void loadConfig() {
		Path configDir = FMLPaths.CONFIGDIR.get().resolve(ErhioTech.MODID);
		File configFile = configDir.resolve(CONFIG_FILE).toFile();

		// 确保配置目录存在
		if (!configDir.toFile().exists()) {
			try {
				Files.createDirectories(configDir);
			} catch (IOException e) {
				return;
			}
		}

		// 如果配置文件不存在，创建默认配置
		if (!configFile.exists()) {
			createDefaultConfig(configFile);
		}

		// 读取配置
		try (FileReader reader = new FileReader(configFile)) {
			Type type = new TypeToken<RecipeRemoveConfig>() {
			}.getType();
			RecipeRemoveConfig config = GSON.fromJson(reader, type);

			// 更新实例数据
			if (config != null) {
				modsToRemove = config.modsToRemove;
				recipesToRemove = config.recipesToRemove;

				// 解析数据
				parseConfig();

			}
		} catch (Exception e) {
			modsToRemove = new ArrayList<>();
			recipesToRemove = new ArrayList<>();
		}
	}

	private void parseConfig() {
		// 清除旧数据
		modIds.clear();
		recipeIds.clear();

		// 添加模组ID
		modIds.addAll(modsToRemove);

		// 解析配方ID
		for (String recipeString : recipesToRemove) {
			try {
				recipeIds.add(ResourceLocation.parse(recipeString));
			} catch (Exception e) {
				log.warn("Invalid recipe ID in config: {}", recipeString);
			}
		}
	}

	private void createDefaultConfig(File configFile) {
		// 默认配置示例
		RecipeRemoveConfig defaultConfig = new RecipeRemoveConfig();
		defaultConfig.modsToRemove = new ArrayList<>();
		defaultConfig.recipesToRemove = new ArrayList<>();

		// 添加一些示例
		defaultConfig.modsToRemove.add("example_mod");
		List<String> itemGroup = List.of(
				// 工作方块
				"minecraft:crafting_table",
				"minecraft:furnace"
		);
		defaultConfig.recipesToRemove.addAll(itemGroup);
		// 工具
		List<String> toolGroup = List.of("_sword", "_pickaxe", "_axe", "_shovel", "_hoe");
		toolGroup.forEach((toolType) -> {
			defaultConfig.recipesToRemove.add("minecraft:wooden" + toolType);
		});

		try (FileWriter writer = new FileWriter(configFile)) {
			GSON.toJson(defaultConfig, writer);
		} catch (IOException exception) {
			log.error("Failed to create default config file", exception);
		}
	}
}