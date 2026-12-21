package cn.erhio.erhiotech.client;

import cn.erhio.erhiotech.ErhioTech;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID, value = Dist.CLIENT)
public class JournalClient {
	/**
	 * 工程手记快捷键
	 */
	static final KeyMapping OPEN = new KeyMapping(
			"key.erhiotech.journal",
			GLFW.GLFW_KEY_J,
			"key.categories.erhiotech"
	);

	/**
	 * 等待聊天界面关闭后再打开手记
	 */
	private static boolean requested;

	/**
	 * 注册客户端入口
	 * @param event 按键注册事件
	 */
	@SubscribeEvent
	public static void register(RegisterKeyMappingsEvent event) {
		event.register(OPEN);
	}

	/**
	 * 提供不依赖快捷键的本地命令
	 * @param event 客户端命令注册事件
	 */
	@SubscribeEvent
	public static void onCommands(RegisterClientCommandsEvent event) {
		CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

		dispatcher.register(Commands.literal("journal")
				.executes((context) -> {
					requested = true;
					return 1;
				})
		);
	}

	/**
	 * 仅在玩家处于世界中且没有其他界面时打开手记
	 * @param event 客户端刻事件
	 */
	@SubscribeEvent
	public static void onTick(ClientTickEvent.Post event) {
		Minecraft client = Minecraft.getInstance();
		while (OPEN.consumeClick()) {
			requested = true;
		}
		if (requested) {
			requested = false;
			if (client.player != null && client.screen == null) {
				client.setScreen(new JournalScreen());
			}
		}
	}
}