package cn.erhio.erhiotech.client.knapping;

import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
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
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.BitSet;
import java.util.List;

/**
 * 石器打制界面, 负责选择图样并显示服务端确认的石坯进度
 */
public class KnappingScreen extends ModularUIScreen {
	private static final int WIDTH = 304;
	private static final int HEIGHT = 210;
	private static final int ROW = 22;
	private static final int VISIBLE = 6;
	private static final int BOARD_X = 10;
	private static final int BOARD_Y = 27;
	private static final int BOARD = 136;
	private static final int GOLD = 0xFFFFD184;
	private static final int INK = 0xFF302C25;

	private final int session;
	private final UIElement root;
	private final List<RecipeHolder<KnappingRecipe>> recipes;
	private RecipeHolder<KnappingRecipe> target;
	private UIElement panel;
	private KnappingGrid grid;
	private BitSet mask;
	private int mistakes;
	private int offset;
	private boolean waiting;
	private boolean finished;
	private String notice;

	/**
	 * 按会话编号打开打制界面或同步已有界面
	 *
	 * @param packet 服务端发来的打制数据包
	 */
	public static void receive(KnappingPayload packet) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null) {
			return;
		}
		if (packet.getAction() == KnappingPayload.OPEN) {
			List<RecipeHolder<KnappingRecipe>> recipes = KnappingRecipe.collect(client.level, client.player.getMainHandItem());
			if (!recipes.isEmpty()) {
				client.setScreen(new KnappingScreen(new UIElement(), packet.getSession(), recipes));
			}
		} else if (client.screen instanceof KnappingScreen screen && screen.session == packet.getSession()) {
			screen.update(packet);
		}
	}

	/**
	 * 初始化打制会话的界面和默认图样
	 *
	 * @param root    随屏幕调整尺寸的根元素
	 * @param session 服务端分配的打制会话编号
	 * @param recipes 按主手工具筛选后的可选配方
	 */
	private KnappingScreen(UIElement root, int session, List<RecipeHolder<KnappingRecipe>> recipes) {
		super(ModularUI.of(UI.of(root, (size) -> {
			return size;
		})), text("title"));
		this.root = root;
		this.session = session;
		this.recipes = recipes;
		target = recipes.getFirst();
		mask = target.value().createMask();
	}

	/**
	 * 重建图样列表和打制网格, 保留当前石坯进度
	 */
	@Override
	public void init() {
		root.clearAllChildren();
		panel = new UIElement() {
			/**
			 * 按面板当前位置绘制背景与配方说明
			 *
			 * @param context LDLib2 界面绘制上下文
			 */
			@Override
			public void drawBackgroundTexture(GUIContext context) {
				drawPanel(context.graphics, (int) getPositionX(), (int) getPositionY());
			}
		};
		position(panel, (width - WIDTH) / 2, (height - HEIGHT) / 2, WIDTH, HEIGHT);
		root.addChild(panel);
		UIElement list = new UIElement();
		position(list, 157, 31, 136, VISIBLE * ROW);
		list.addEventListener(UIEvents.CLICK, (event) -> {
			int row = (int) Math.floor((event.y - list.getPositionY()) / ROW);
			int index = offset + row;
			if (event.button == 0 && row >= 0 && row < VISIBLE && index < recipes.size()) {
				select(recipes.get(index));
			}
		});
		panel.addEventListener(UIEvents.MOUSE_WHEEL, (event) -> {
			int left = (int) list.getPositionX();
			int top = (int) list.getPositionY();
			if (event.x >= left && event.x < left + 136 && event.y >= top && event.y < top + VISIBLE * ROW) {
				scroll(event.deltaY > 0 ? -1 : 1);
			}
		});
		panel.addChild(list);
		grid = createGrid();
		panel.addChild(grid);
		super.init();
	}

	/**
	 * 设置元素相对父容器的固定位置和尺寸
	 *
	 * @param element 要设置布局的界面元素
	 * @param x       元素左边位置
	 * @param y       元素顶部位置
	 * @param width   元素宽度
	 * @param height  元素高度
	 */
	private static void position(UIElement element, int x, int y, int width, int height) {
		element.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
			layout.width(width);
			layout.height(height);
		});
	}

	/**
	 * 在石坯区域内居中布置网格, 等待服务器确认后才允许下一次敲击
	 *
	 * @return 显示当前石坯状态的交互网格
	 */
	private KnappingGrid createGrid() {
		KnappingRecipe recipe = target.value();
		int span = Math.max(1, Math.max(recipe.getWidth(), recipe.getHeight()));
		int step = Math.clamp((BOARD - 3) / span, 1, 19);
		int x = BOARD_X + (BOARD - step * recipe.getWidth()) / 2;
		int y = BOARD_Y + (BOARD - step * recipe.getHeight()) / 2;
		KnappingGrid created = new KnappingGrid(recipe, step, x, y, (cell) -> {
			if (!waiting) {
				waiting = true;
				send(cell);
			}
		});
		created.update(recipe, mask);
		return created;
	}

	/**
	 * 切换图样后按新尺寸重建网格
	 */
	private void refreshGrid() {
		if (grid != null) {
			panel.removeChild(grid);
		}
		grid = createGrid();
		panel.addChild(grid);
	}

	/**
	 * 在尚未开工且没有待确认敲击时切换图样
	 *
	 * @param holder 玩家选中的配方条目
	 */
	private void select(RecipeHolder<KnappingRecipe> holder) {
		if (started() || waiting || holder == target) {
			return;
		}
		target = holder;
		mask = holder.value().createMask();
		refreshGrid();
		notice = null;
	}

	/**
	 * 更新图样列表的滚动偏移
	 *
	 * @param delta 滚动方向对应的行数
	 */
	private void scroll(int delta) {
		int max = Math.max(0, recipes.size() - VISIBLE);
		offset = Math.clamp(max, 0, offset + delta);
	}

	/**
	 * 绘制图样列表, 材料, 容错次数和待敲除格数
	 *
	 * @param graphics 界面绘制上下文
	 * @param x        面板左上角的横坐标
	 * @param y        面板左上角的纵坐标
	 */
	private void drawPanel(GuiGraphics graphics, int x, int y) {
		graphics.fill(x, y, x + WIDTH, y + HEIGHT, 0xFF192C30);
		graphics.renderOutline(x, y, WIDTH, HEIGHT, 0xFFBA9360);
		graphics.drawString(font, title, x + 12, y + 12, GOLD, false);
		KnappingRecipe recipe = target.value();
		graphics.drawString(font, text("left", recipe.remaining(mask)), x + 157, y + 12, GOLD, false);
		graphics.fill(x + BOARD_X, y + BOARD_Y, x + BOARD_X + BOARD, y + BOARD_Y + BOARD, 0xFF0D191B);
		for (int row = 0; row < VISIBLE; row++) {
			int index = offset + row;
			if (index >= recipes.size()) {
				break;
			}
			ItemStack stack = recipes.get(index).value().getResult();
			int line = y + 31 + row * ROW;
			graphics.fill(x + 157, line, x + 293, line + ROW - 2, recipes.get(index) == target ? GOLD : 0xFFD3C3A6);
			graphics.renderItem(stack, x + 160, line + 2);
			graphics.drawString(font, font.substrByWidth(stack.getHoverName(), 111).getString(), x + 179, line + 6, INK, false);
		}
		drawMaterials(graphics, x, y, recipe);
		graphics.drawString(font, text("tolerance", tolerance(recipe)), x + 157, y + 168, 0xFFE4EBD9, false);
		graphics.drawString(font, text("hint"), x + 12, y + 184, 0xFFE4EBD9, false);
		String status = notice != null ? notice : started() ? "exit" : "preview";
		graphics.drawString(font, text(status), x + 12, y + 197, notice == null ? GOLD : 0xFFFF9473, false);
	}

	/**
	 * 为每组材料绘制一个代表物品和所需数量
	 *
	 * @param graphics 界面绘制上下文
	 * @param x        面板左上角的横坐标
	 * @param y        面板左上角的纵坐标
	 * @param recipe   当前打制配方
	 */
	private void drawMaterials(GuiGraphics graphics, int x, int y, KnappingRecipe recipe) {
		List<SizedIngredient> materials = recipe.getMaterials();
		for (int index = 0; index < materials.size(); index++) {
			int left = x + 12 + index * 44;
			if (left + 40 > x + 146) {
				break;
			}
			ItemStack[] items = materials.get(index).getItems();
			if (items.length == 0) {
				continue;
			}
			graphics.renderItem(items[0], left, y + 165);
			graphics.drawString(font, Component.literal("×" + materials.get(index).count()), left + 19, y + 169, GOLD, false);
		}
	}

	/**
	 * 根据主手工具和已误击次数计算剩余容错
	 *
	 * @param recipe 当前打制配方
	 * @return 剩余容错次数, 工具不匹配时为 0
	 */
	private int tolerance(KnappingRecipe recipe) {
		KnappingCatalyst catalyst = recipe.getCatalyst(minecraft.player.getMainHandItem());
		if (catalyst == null) {
			return 0;
		}
		return Math.max(0, catalyst.getTolerance() - mistakes);
	}

	/**
	 * 根据石坯缺格或误击记录判断是否已经开工
	 *
	 * @return 已敲除格子或已误击时返回 {@code true}
	 */
	private boolean started() {
		KnappingRecipe recipe = target.value();
		return mistakes > 0 || mask.cardinality() != recipe.getWidth() * recipe.getHeight();
	}

	/**
	 * 在界面的可选图样中查找服务端指定的配方
	 *
	 * @param name 配方 ID
	 * @return 匹配的配方条目, 未找到时为 null
	 */
	private RecipeHolder<KnappingRecipe> find(String name) {
		for (RecipeHolder<KnappingRecipe> holder : recipes) {
			if (holder.id().toString().equals(name)) {
				return holder;
			}
		}
		return null;
	}

	/**
	 * 同步服务端确认的石坯, 误击次数和会话状态
	 *
	 * @param packet 当前会话的服务端数据包
	 */
	private void update(KnappingPayload packet) {
		waiting = false;
		mask = packet.getMask();
		mistakes = packet.getMistakes();
		RecipeHolder<KnappingRecipe> locked = find(packet.getRecipe());
		if (locked != null && locked != target) {
			target = locked;
			refreshGrid();
		} else if (grid != null) {
			grid.update(target.value(), mask);
		}
		switch (packet.getAction()) {
			case KnappingPayload.SHORTAGE -> notice = "shortage";
			case KnappingPayload.CRACK -> notice = "crack";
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

	/**
	 * 将当前会话的敲击或关闭请求发给服务端
	 *
	 * @param action 敲击格子下标或会话控制值
	 */
	private void send(int action) {
		PacketDistributor.sendToServer(new KnappingPayload(session, action, target.id().toString(), mask, mistakes));
	}

	/**
	 * 界面退出时通知服务端关闭尚未结束的会话
	 */
	@Override
	public void removed() {
		if (!finished && minecraft.getConnection() != null) {
			send(KnappingPayload.CLOSE);
		}
		super.removed();
	}

	/**
	 * 创建打制界面与 JEI 共用的本地化文本
	 *
	 * @param key  打制翻译键的后缀
	 * @param args 翻译文本的格式化参数
	 * @return 可翻译的文本组件
	 */
	public static Component text(String key, Object... args) {
		return Component.translatable(EtTranKeys.langKey("knapping", key), args);
	}
}