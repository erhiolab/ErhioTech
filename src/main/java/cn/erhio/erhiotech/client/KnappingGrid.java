package cn.erhio.erhiotech.client;

import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import dev.vfyjxf.taffy.style.TaffyPosition;
import net.minecraft.client.gui.GuiGraphics;

import java.util.function.IntConsumer;

/**
 * @author Erhai_lake
 */
public class KnappingGrid extends UIElement {
	private final int step;
	private final boolean interactive;
	private KnappingPattern target;
	private long mask = KnappingPattern.BLANK;

	// 手记和 JEI 仅显示轮廓
	public KnappingGrid(KnappingPattern target, int step, int x, int y) {
		this(target, step, x, y, null);
	}

	// 一个元素处理整张图样, 仅实操界面接收落点
	public KnappingGrid(KnappingPattern target, int step, int x, int y, IntConsumer strike) {
		this.step = step;
		this.target = target;
		interactive = strike != null;
		layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
			layout.width(step * KnappingPattern.SIZE);
			layout.height(step * KnappingPattern.SIZE);
		});
		setAllowHitTest(interactive);
		if (interactive) {
			addEventListener(UIEvents.CLICK, (event) -> {
				int cell = cellAt(event.x, event.y);
				if (event.button == 0 && cell >= 0 && KnappingPattern.exposed(mask, cell)) {
					strike.accept(cell);
				}
			});
		}
	}

	// 切换预览或同步服务器确认的石坯
	public void update(KnappingPattern target, long mask) {
		this.target = target;
		this.mask = mask;
	}

	// 排除格线以免误击相邻格
	private int cellAt(float mouseX, float mouseY) {
		int x = (int) Math.floor(mouseX - getPositionX());
		int y = (int) Math.floor(mouseY - getPositionY());
		int size = step * KnappingPattern.SIZE;
		if (x < 0 || y < 0 || x >= size || y >= size || x % step == step - 1 || y % step == step - 1) {
			return -1;
		}
		return y / step * KnappingPattern.SIZE + x / step;
	}

	// 金色保留, 浅灰可敲, 深灰尚未暴露
	@Override
	public void drawBackgroundTexture(GUIContext context) {
		GuiGraphics graphics = context.graphics;
		int hover = interactive && isHover() ? cellAt(context.localMouseX, context.localMouseY) : -1;
		for (int cell = 0; cell < KnappingPattern.CELLS; cell++) {
			long bit = 1L << cell;
			if ((mask & bit) == 0) {
				continue;
			}
			int x = (int) getPositionX() + cell % KnappingPattern.SIZE * step;
			int y = (int) getPositionY() + cell / KnappingPattern.SIZE * step;
			boolean keep = (target.getOutline() & bit) != 0;
			boolean exposed = interactive && KnappingPattern.exposed(mask, cell);
			int color = keep ? 0xFFC98D44 : exposed ? 0xFF9FA9A6 : 0xFF616E70;
			graphics.fill(x, y, x + step - 1, y + step - 1, color);
			if (interactive) {
				graphics.fill(x, y, x + step - 1, y + 2, keep ? 0xFFFFD184 : 0x33FFFFFF);
				graphics.fill(x, y + step - 3, x + step - 1, y + step - 1, 0x44000000);
			}
			if (cell == hover && exposed) {
				graphics.renderOutline(x, y, step - 1, step - 1, keep ? 0xFFFF5544 : 0xFFFFFFFF);
			}
		}
	}
}