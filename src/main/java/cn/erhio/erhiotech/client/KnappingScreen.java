package cn.erhio.erhiotech.client;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.network.KnappingPayload;
import com.lowdragmc.lowdraglib2.gui.holder.ModularUIScreen;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import dev.vfyjxf.taffy.style.TaffyPosition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * @author Erhai_lake
 */
public class KnappingScreen extends ModularUIScreen {
	private static final int WIDTH = 304;
	private static final int HEIGHT = 210;
	private static final int ROW = 22;
	private static final KnappingPattern[] PATTERNS = KnappingPattern.values();
	private static final int GOLD = 0xFFFFD184;
	private static final int INK = 0xFF302C25;

	private final int session;
	private final UIElement root;
	private final boolean hammer;
	private KnappingGrid grid;
	private KnappingPattern target = KnappingPattern.HAMMER;
	private long mask = KnappingPattern.BLANK;
	private boolean waiting;
	private boolean cracked;
	private boolean finished;
	private String notice;

	// 开启界面或接收当前会话的敲击结果
	public static void receive(KnappingPayload packet) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null) {
			return;
		}
		if (packet.getAction() == KnappingPayload.OPEN) {
			client.setScreen(new KnappingScreen(new UIElement(), packet.getSession(),
					EtTools.STONE_HAMMER.isIn(client.player.getMainHandItem())));
		} else if (client.screen instanceof KnappingScreen screen && screen.session == packet.getSession()) {
			screen.update(packet);
		}
	}

	// 根元素跟随屏幕尺寸
	private KnappingScreen(UIElement root, int session, boolean hammer) {
		super(ModularUI.of(UI.of(root, (size) -> {
			return size;
		})), text("title"));
		this.root = root;
		this.session = session;
		this.hammer = hammer;
	}

	// 创建独立的图样按钮和格子, 调整分辨率时保留进度
	@Override
	public void init() {
		root.clearAllChildren();
		UIElement panel = new UIElement() {
			@Override
			public void drawBackgroundTexture(GUIContext context) {
				drawPanel(context.graphics, (int) getPositionX(), (int) getPositionY());
			}
		};
		position(panel, (width - WIDTH) / 2, (height - HEIGHT) / 2, WIDTH, HEIGHT);
		root.addChild(panel);
		for (KnappingPattern pattern : PATTERNS) {
			UIElement button = new UIElement();
			position(button, 157, 31 + pattern.ordinal() * ROW, 136, ROW - 2);
			button.addEventListener(UIEvents.CLICK, (event) -> {
				if (event.button == 0 && !started() && !waiting) {
					target = pattern;
					grid.update(target, mask);
					notice = null;
				}
			});
			panel.addChild(button);
		}
		grid = new KnappingGrid(target, 19, 12, 29, (cell) -> {
			if (!waiting) {
				waiting = true;
				send(target.ordinal() * KnappingPattern.CELLS + cell);
			}
		});
		grid.update(target, mask);
		panel.addChild(grid);
		super.init();
	}

	// 使用相对父容器的固定尺寸
	private static void position(UIElement element, int x, int y, int width, int height) {
		element.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
			layout.width(width);
			layout.height(height);
		});
	}

	// 绘制用料, 工具容错和实时剩余格数
	private void drawPanel(GuiGraphics graphics, int x, int y) {
		graphics.fill(x, y, x + WIDTH, y + HEIGHT, 0xFF192C30);
		graphics.renderOutline(x, y, WIDTH, HEIGHT, 0xFFBA9360);
		graphics.drawString(font, title, x + 12, y + 12, GOLD, false);
		graphics.drawString(font, text("left", Long.bitCount(mask & ~target.getOutline())), x + 157, y + 12, GOLD, false);
		graphics.fill(x + 10, y + 27, x + 146, y + 163, 0xFF0D191B);
		for (KnappingPattern pattern : PATTERNS) {
			int row = y + 31 + pattern.ordinal() * ROW;
			ItemStack head = pattern.getOutput().asStack();
			graphics.fill(x + 157, row, x + 293, row + ROW - 2, pattern == target ? GOLD : 0xFFD3C3A6);
			graphics.renderItem(head, x + 160, row + 2);
			graphics.drawString(font, font.substrByWidth(head.getHoverName(), 111).getString(), x + 179, row + 6, INK, false);
		}
		graphics.drawString(font, text("cost", target.getCost()), x + 12, y + 168, GOLD, false);
		graphics.drawString(font, text(cracked ? "fragile" : hammer ? "hammer" : "flake"), x + 157, y + 168, 0xFFE4EBD9, false);
		graphics.drawString(font, text("hint"), x + 12, y + 181, 0xFFE4EBD9, false);
		String status = notice != null ? notice : started() ? "exit" : "preview";
		graphics.drawString(font, text(status), x + 12, y + 194, notice == null ? GOLD : 0xFFFF9473, false);
	}

	// 首次误击也算开工
	private boolean started() {
		return cracked || mask != KnappingPattern.BLANK;
	}

	// 服务端确认后更新石坯
	private void update(KnappingPayload packet) {
		waiting = false;
		mask = packet.getMask();
		grid.update(target, mask);
		switch (packet.getAction()) {
			case KnappingPayload.SHORTAGE -> notice = "shortage";
			case KnappingPayload.CRACK -> {
				cracked = true;
				notice = "crack";
			}
			case KnappingPayload.DONE, KnappingPayload.BROKEN, KnappingPayload.CLOSE -> {
				finished = true;
				onClose();
				if (packet.getAction() == KnappingPayload.BROKEN) {
					minecraft.player.displayClientMessage(text("broken"), true);
				}
			}
			default -> notice = null;
		}
	}

	// 客户端只上传操作编号
	private void send(int action) {
		PacketDistributor.sendToServer(new KnappingPayload(session, action, 0L));
	}

	// 退出后销毁未完成的石坯
	@Override
	public void removed() {
		if (!finished && minecraft.getConnection() != null) {
			send(KnappingPayload.CLOSE);
		}
		super.removed();
	}

	// 打制界面与 JEI 共用翻译
	public static Component text(String key, Object... args) {
		return Component.translatable(EtTranKeys.langKey("knapping", key), args);
	}
}