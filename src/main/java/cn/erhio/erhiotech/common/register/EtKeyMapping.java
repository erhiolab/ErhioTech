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
		OPEN = new KeyMapping(
				EtTranKeys.KEY_JOURNAL,
				GLFW.GLFW_KEY_J,
				EtTranKeys.KEY_CATEGORY
		);
	}
}