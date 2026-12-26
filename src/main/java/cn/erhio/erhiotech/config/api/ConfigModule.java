package cn.erhio.erhiotech.config.api;

import cn.erhio.erhiotech.ErhioTech;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 通用配置模块基类
 */
public abstract class ConfigModule {
	protected final ModConfigSpec.Builder builder;
	protected final String path;

	/**
	 * 进入模块分组后调用配置项定义方法
	 *
	 * @param builder 配置规格构建器
	 * @param path    模块分组名称
	 */
	public ConfigModule(ModConfigSpec.Builder builder, String path) {
		this.builder = builder;
		this.path = path;

		builder.translation(translationKey(path))
				.push(path);

		addConfigs();

		builder.pop();
	}

	/**
	 * 在构造器设置的模块分组内定义配置项
	 */
	protected abstract void addConfigs();

	/**
	 * 生成本模块配置项的界面翻译键
	 *
	 * @param name 配置项名称
	 * @return 形如 {@code erhiotech.config.<path>.<name>} 的翻译键
	 */
	protected String key(String name) {
		return translationKey(path, name);
	}

	/**
	 * 将路径片段拼接为模组配置的界面翻译键
	 *
	 * @param path 翻译键的路径片段
	 * @return 带 {@code erhiotech.config.} 前缀的翻译键
	 */
	public static String translationKey(String... path) {
		return ErhioTech.MODID + ".config." + String.join(".", path);
	}

	/**
	 * 检查配置值是否为字符串
	 *
	 * @param object 待检查的配置值
	 * @return 配置值为字符串时返回 {@code true}
	 */
	public static boolean validateString(Object object) {
		return object instanceof String;
	}
}