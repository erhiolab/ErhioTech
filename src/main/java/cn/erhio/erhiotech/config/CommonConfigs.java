package cn.erhio.erhiotech.config;

import cn.erhio.erhiotech.config.api.ConfigModule;
import cn.erhio.erhiotech.config.common.RecipeRemoveConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 模组通用配置的定义入口
 */
public class CommonConfigs {
	private static final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

	/**
	 * 注册给 NeoForge 的通用配置规格
	 */
	public static final ModConfigSpec SPEC;

	/**
	 * 配方移除配置
	 */
	public static final RecipeRemoveConfig RECIPE_REMOVE = new RecipeRemoveConfig(builder);

	static {
		builder.comment("All settings below only take effect after restarting "
						+ "the server or client.")
				.translation(ConfigModule.translationKey("general"))
				.push("general");

		SPEC = builder.build();
		builder.pop();
	}
}