package cn.erhio.erhiotech.compat.jade.element;

import cn.erhio.erhiotech.api.EtApis;
import lombok.AllArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import snownee.jade.api.ui.Element;
import snownee.jade.overlay.DisplayHelper;

@AllArgsConstructor
public class DryingSlotElement extends Element {
	private static final ResourceLocation CHECKMARK = EtApis.loadVanilla("icon/checkmark");
	private static final int SIZE = 18;
	private final ItemStack stack;
	private final String label;

	@Override
	public void render(GuiGraphics graphics, float x, float y, float alpha, float frameTime) {
		DisplayHelper helper = DisplayHelper.INSTANCE;

		helper.drawItem(graphics, x + 1.0F, y + 1.0F, stack, 1.0F, label);

		if (label == null) {
			graphics.blitSprite(CHECKMARK, (int) x + 9, (int) y + 10, 9, 8);
		}
	}

	@Override
	public Vec2 getSize() {
		return new Vec2(SIZE, SIZE);
	}
}