package cn.erhio.erhiotech.compat.guideme.recipe.knapping;

import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import guideme.color.ConstantColor;
import guideme.document.LytRect;
import guideme.document.block.LytBlock;
import guideme.layout.LayoutContext;
import guideme.render.RenderContext;
import lombok.AllArgsConstructor;
import net.minecraft.client.renderer.MultiBufferSource;

@AllArgsConstructor
public class KnappingPatternBlock extends LytBlock {
	private static final int STEP = 8;
	private static final int PADDING = 4;
	private static final ConstantColor BOARD_COLOR = new ConstantColor(0xFF0D191B);
	private static final ConstantColor KEEP_COLOR = new ConstantColor(0xFFC98D44);
	private static final ConstantColor KNOCK_COLOR = new ConstantColor(0xFF616E70);

	private final KnappingRecipe recipe;

	@Override
	protected LytRect computeLayout(LayoutContext context, int x, int y, int availableWidth) {
		int width = recipe.getWidth() * STEP + PADDING * 2;
		int height = recipe.getHeight() * STEP + PADDING * 2;

		if (width > availableWidth) {
			float scale = (float) availableWidth / width;
			width = Math.round(width * scale);
			height = Math.round(height * scale);
		}

		return new LytRect(x, y, width, height);
	}

	@Override
	protected void onLayoutMoved(int deltaX, int deltaY) {
	}

	@Override
	public void renderBatch(RenderContext context, MultiBufferSource buffers) {
	}

	// 底板与图样, 金色保留, 深灰待敲
	@Override
	public void render(RenderContext context) {
		context.fillRect(bounds, BOARD_COLOR);

		int columns = recipe.getWidth();
		int rows = recipe.getHeight();
		int step = Math.clamp(bounds.width() / Math.max(1, columns), 1, STEP);
		int originX = bounds.x() + (bounds.width() - step * columns) / 2;
		int originY = bounds.y() + (bounds.height() - step * rows) / 2;

		for (int cell = 0; cell < columns * rows; cell++) {
			int cellX = originX + cell % columns * step;
			int cellY = originY + cell / columns * step;
			ConstantColor color = recipe.getOutline().get(cell) ? KEEP_COLOR : KNOCK_COLOR;
			context.fillRect(cellX, cellY, step - 1, step - 1, color);
		}
	}
}