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
 * @author Erhai_lake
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

	// 开启界面或接收当前会话的敲击结果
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

	// 根元素跟随屏幕尺寸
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

	// 创建图样列表和格子, 调整分辨率时保留进度
	@Override
	public void init() {
		root.clearAllChildren();
		panel = new UIElement() {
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

	// 按图样尺寸铺满左侧区域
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

	// 换配方后重建格子以重新铺满左侧区域
	private void refreshGrid() {
		if (grid != null) {
			panel.removeChild(grid);
		}
		grid = createGrid();
		panel.addChild(grid);
	}

	// 未开工时可切换要打的配方
	private void select(RecipeHolder<KnappingRecipe> holder) {
		if (started() || waiting || holder == target) {
			return;
		}
		target = holder;
		mask = holder.value().createMask();
		refreshGrid();
		notice = null;
	}

	// 列表超出六行时滚动
	private void scroll(int delta) {
		int max = Math.max(0, recipes.size() - VISIBLE);
		offset = Math.clamp(max, 0, offset + delta);
	}

	// 绘制用料, 容错次数和实时剩余格数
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

	// 每个用料候选占一个格子并标出数量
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

	// 剩余容错次数取自当前主手匹配的催化剂
	private int tolerance(KnappingRecipe recipe) {
		KnappingCatalyst catalyst = recipe.getCatalyst(minecraft.player.getMainHandItem());
		if (catalyst == null) {
			return 0;
		}
		return Math.max(0, catalyst.getTolerance() - mistakes);
	}

	// 首次误击也算开工
	private boolean started() {
		KnappingRecipe recipe = target.value();
		return mistakes > 0 || mask.cardinality() != recipe.getWidth() * recipe.getHeight();
	}

	// 按标识回查列表中的配方
	private RecipeHolder<KnappingRecipe> find(String name) {
		for (RecipeHolder<KnappingRecipe> holder : recipes) {
			if (holder.id().toString().equals(name)) {
				return holder;
			}
		}
		return null;
	}

	// 服务端确认后更新石坯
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

	// 客户端只上传目标配方和落点
	private void send(int action) {
		PacketDistributor.sendToServer(new KnappingPayload(session, action, target.id().toString(), mask, mistakes));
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