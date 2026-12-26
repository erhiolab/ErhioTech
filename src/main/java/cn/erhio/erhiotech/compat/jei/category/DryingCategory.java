package cn.erhio.erhiotech.compat.jei.category;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import com.lowdragmc.lowdraglib2.gui.texture.SpriteTexture;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.Horizontal;
import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import com.lowdragmc.lowdraglib2.integration.xei.jei.ModularUIRecipeCategory;
import dev.vfyjxf.taffy.style.TaffyPosition;
import lombok.Getter;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;

/**
 * @author Erhai_lake
 */
public class DryingCategory extends ModularUIRecipeCategory<RecipeHolder<DryingRecipe>> {
	private static final int WIDTH = 120;
	private static final int HEIGHT = 52;
	private static final int INPUT_X = 14;
	private static final int INPUT_Y = 13;
	private static final int IMAGE_X = 7;
	private static final int IMAGE_Y = 18;
	private static final int ARROW_X = 42;
	private static final int ARROW_Y = 18;
	private static final int OUTPUT_X = 88;
	private static final int OUTPUT_Y = 17;
	private static final int TEXT_X = 13;
	private static final int TEXT_Y = 8;
	private static final int TEXT_WIDTH = 96;
	private static final int TEXT_HEIGHT = 10;
	private static final int PICTURE_SIZE = 32;
	private static final ResourceLocation IMAGE = EtApis.loadResource("textures/gui/jei/test.png");
	private static final ResourceLocation PIC = EtApis.loadResource("textures/gui/jei/drying/drying.png");
	private static final ResourceLocation ARROW = EtApis.loadResource("textures/gui/jei/drying/arrow.png");
	private static final SpriteTexture PICTURE = SpriteTexture.of(PIC);

	@Getter
	private final IDrawable icon;

	public DryingCategory(IGuiHelper helper) {
		super(DryingCategory::createUI);
		icon = helper.createDrawableItemStack(FunctionalBlocks.DRYING_RACK.asStack());
	}

	@Override
	public RecipeType<RecipeHolder<DryingRecipe>> getRecipeType() {
		return JeiRecipeType.DRYING;
	}

	@Override
	public Component getTitle() {
		return FunctionalBlocks.DRYING_RACK.get().getName();
	}

	@Override
	public int getWidth() {
		return WIDTH;
	}

	@Override
	public int getHeight() {
		return HEIGHT;
	}

	// 使用 JEI 原生槽位: 输入不画底图, 输出使用 JEI 产物底图
	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<DryingRecipe> holder, IFocusGroup focuses) {
		DryingRecipe recipe = holder.value();
		builder.addSlot(RecipeIngredientRole.INPUT, INPUT_X, INPUT_Y)
				.addIngredients(recipe.getIngredient());
		builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y)
				.addItemStack(recipe.getResult())
				.setOutputSlotBackground();
	}

	// 在 JEI 原生槽位之前绘制晾晒图片, 使输入物品显示在图片上层
	@Override
	public void draw(RecipeHolder<DryingRecipe> recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
		PICTURE.draw(guiGraphics, (float) mouseX, (float) mouseY, IMAGE_X, IMAGE_Y, PICTURE_SIZE, PICTURE_SIZE, 0.0F);
		guiGraphics.flush();
	}

	// 箭头图片直接加载整图, 当前使用 arrow.png
	private static UIElement arrow() {
		UIElement image = new UIElement();
		image.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(ARROW_X);
			layout.top(ARROW_Y);
			layout.width(32);
			layout.height(16);
		});
		image.style((style) -> {
			style.backgroundTexture(SpriteTexture.of(ARROW));
		});
		return image;
	}

	// 居中标注加工时间, 刻数向上取整为秒
	private static Label timeLabel(DryingRecipe recipe) {
		Label label = new Label();
		label.setText(Component.literal("⏱ : " + seconds(recipe.getTime()) + "s"));
		label.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(TEXT_X);
			layout.top(TEXT_Y);
			layout.width(TEXT_WIDTH);
			layout.height(TEXT_HEIGHT);
		});
		label.textStyle((style) -> {
			style.fontSize(9.0F);
			style.textColor(0xFF38332B);
			style.textShadow(false);
			style.textAlignHorizontal(Horizontal.CENTER);
		});
		return label;
	}

	// 仅用 LDLib2 绘制箭头与加工时间, 物品槽全部交给 JEI 原生渲染
	private static ModularUI createUI(RecipeHolder<DryingRecipe> holder) {
		UIElement root = new UIElement();
		root.layout((layout) -> {
			layout.width(WIDTH);
			layout.height(HEIGHT);
		});
		root.addChild(arrow());
		root.addChild(timeLabel(holder.value()));
		return ModularUI.of(UI.of(root));
	}

	// 将刻数向上取整为秒
	private static int seconds(int ticks) {
		return Math.max(0, (ticks + 19) / 20);
	}
}