package cn.erhio.erhiotech.compat.jade.element;

import cn.erhio.erhiotech.api.EtApis;
import lombok.AllArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import snownee.jade.api.ui.Element;
import snownee.jade.overlay.DisplayHelper;

/**
 * 晾晒架提示中的单个物品槽
 */
@AllArgsConstructor
public class DryingSlotElement extends Element {
	private static final ResourceLocation CHECKMARK = EtApis.loadVanilla("icon/checkmark");
	private static final int SIZE = 18;
	private final ItemStack stack;
	private final String label;

	/**
	 * 绘制物品和剩余时间, 晾晒完成后显示勾号
	 *
	 * @param graphics  界面绘制上下文
	 * @param x         槽位左边位置
	 * @param y         槽位顶部位置
	 * @param alpha     Jade 传入的透明度
	 * @param frameTime 当前帧时间参数
	 */
	@Override
	public void render(GuiGraphics graphics, float x, float y, float alpha, float frameTime) {
		DisplayHelper helper = DisplayHelper.INSTANCE;

		helper.drawItem(graphics, x + 1.0F, y + 1.0F, stack, 1.0F, label);

		if (label == null) {
			graphics.blitSprite(CHECKMARK, (int) x + 9, (int) y + 10, 9, 8);
		}
	}

	/**
	 * 提供物品槽的布局尺寸
	 *
	 * @return 以像素为单位的宽度和高度
	 */
	@Override
	public Vec2 getSize() {
		return new Vec2(SIZE, SIZE);
	}
}