package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.api.EtTranKeys;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class EtKeyMapping {
	/**
	 * 工程手记快捷键
	 */
	public static final KeyMapping OPEN;

	static {
		OPEN = addKeyMapping(EtTranKeys.KEY_JOURNAL, GLFW.GLFW_KEY_J);
	}

	private static KeyMapping addKeyMapping(String name, int key) {
		return new KeyMapping(name, key, EtTranKeys.KEY_CATEGORY);
	}
}