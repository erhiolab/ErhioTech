package cn.erhio.erhiotech.common.register;

import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class EtKeyMapping {
	/**
	 * 工程手记快捷键
	 */
	public static final KeyMapping OPEN;

	static {
		OPEN = new KeyMapping(
				"key.erhiotech.journal",
				GLFW.GLFW_KEY_J,
				"key.categories.erhiotech"
		);
	}
}