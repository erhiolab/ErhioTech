package cn.erhio.erhiotech.config;

import cn.erhio.erhiotech.config.api.ConfigModule;
import cn.erhio.erhiotech.config.common.RecipeRemoveConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfigs {
	private static final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
	public static final ModConfigSpec SPEC;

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