package cn.erhio.erhiotech.client.knapping;

import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import dev.vfyjxf.taffy.style.TaffyPosition;
import net.minecraft.client.gui.GuiGraphics;

import java.util.BitSet;
import java.util.function.IntConsumer;

/**
 * 石器打制网格, 支持配方预览和敲击操作
 */
public class KnappingGrid extends UIElement {
	private final int step;
	private final int x;
	private final int y;
	private final boolean interactive;
	private KnappingRecipe target;
	private BitSet mask;

	/**
	 * 创建用于配方预览的网格
	 *
	 * @param recipe 打制配方
	 * @param step   每格边长, 单位为像素
	 * @param x      相对父元素的左边位置
	 * @param y      相对父元素的顶部位置
	 */
	public KnappingGrid(KnappingRecipe recipe, int step, int x, int y) {
		this(recipe, step, x, y, null);
	}

	/**
	 * 创建网格, 有回调时接收对已暴露格子的左键敲击
	 *
	 * @param recipe 打制配方
	 * @param step   每格边长, 单位为像素
	 * @param x      相对父元素的左边位置
	 * @param y      相对父元素的顶部位置
	 * @param strike 接收敲击格子下标的回调, 可为 null
	 */
	public KnappingGrid(KnappingRecipe recipe, int step, int x, int y, IntConsumer strike) {
		this.step = step;
		this.x = x;
		this.y = y;

		interactive = strike != null;
		setAllowHitTest(interactive);
		update(recipe, recipe.createMask());

		if (interactive) {
			addEventListener(UIEvents.CLICK, (event) -> {
				int cell = cellAt(event.x, event.y);
				if (event.button == 0 && cell >= 0 && target.exposed(mask, cell)) {
					strike.accept(cell);
				}
			});
		}
	}

	/**
	 * 切换打制图样或同步石坯状态
	 *
	 * @param recipe 要展示的打制配方
	 * @param mask   当前尚未敲除的格子
	 */
	public void update(KnappingRecipe recipe, BitSet mask) {
		target = recipe;
		this.mask = mask;

		layout((style) -> {
			style.positionType(TaffyPosition.ABSOLUTE);
			style.left(x);
			style.top(y);
			style.width(step * recipe.getWidth());
			style.height(step * recipe.getHeight());
		});
	}

	/**
	 * 根据鼠标位置查找格子, 跳过格线
	 *
	 * @param mouseX 鼠标横坐标
	 * @param mouseY 鼠标纵坐标
	 * @return 从上到下按行排列的格子下标, 未命中时为 -1
	 */
	private int cellAt(float mouseX, float mouseY) {
		int cellX = (int) Math.floor(mouseX - getPositionX());
		int cellY = (int) Math.floor(mouseY - getPositionY());
		int sizeX = step * target.getWidth();
		int sizeY = step * target.getHeight();

		if (cellX < 0 || cellY < 0 || cellX >= sizeX || cellY >= sizeY || cellX % step == step - 1 || cellY % step == step - 1) {
			return -1;
		}
		return cellY / step * target.getWidth() + cellX / step;
	}

	/**
	 * 金色绘制保留格, 浅灰色绘制可敲格, 深灰色绘制未暴露格
	 *
	 * @param context LDLib2 界面绘制上下文
	 */
	@Override
	public void drawBackgroundTexture(GUIContext context) {
		GuiGraphics graphics = context.graphics;

		int hover = interactive && isHover() ? cellAt(context.localMouseX, context.localMouseY) : -1;
		int cells = target.getWidth() * target.getHeight();

		for (int cell = 0; cell < cells; cell++) {
			if (!mask.get(cell)) {
				continue;
			}
			int cellX = (int) getPositionX() + cell % target.getWidth() * step;
			int cellY = (int) getPositionY() + cell / target.getWidth() * step;
			boolean keep = target.getOutline().get(cell);
			boolean exposed = interactive && target.exposed(mask, cell);
			int color = keep ? 0xFFC98D44 : exposed ? 0xFF9FA9A6 : 0xFF616E70;
			graphics.fill(cellX, cellY, cellX + step - 1, cellY + step - 1, color);

			if (interactive) {
				graphics.fill(cellX, cellY, cellX + step - 1, cellY + 2, keep ? 0xFFFFD184 : 0x33FFFFFF);
				graphics.fill(cellX, cellY + step - 3, cellX + step - 1, cellY + step - 1, 0x44000000);
			}
			if (cell == hover && exposed) {
				graphics.renderOutline(cellX, cellY, step - 1, step - 1, keep ? 0xFFFF5544 : 0xFFFFFFFF);
			}
		}
	}
}