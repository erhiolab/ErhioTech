package cn.erhio.erhiotech.compat.jei.category;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.register.block.FunctionalBlocks;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.texture.SpriteTexture;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.Horizontal;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ItemSlot;
import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import com.lowdragmc.lowdraglib2.integration.xei.IngredientIO;
import com.lowdragmc.lowdraglib2.integration.xei.jei.ModularUIRecipeCategory;
import dev.vfyjxf.taffy.style.TaffyPosition;
import lombok.Getter;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.Arrays;

/**
 * @author Erhai_lake
 */
public class DryingCategory extends ModularUIRecipeCategory<RecipeHolder<DryingRecipe>> {
	private static final int WIDTH = 120;
	private static final int HEIGHT = 52;
	private static final int INPUT_X = 14;
	private static final int INPUT_Y = 17;
	private static final int IMAGE_X = 7;
	private static final int IMAGE_Y = 10;
	private static final int ARROW_X = 46;
	private static final int ARROW_Y = 18;
	private static final int OUTPUT_X = 64;
	private static final int OUTPUT_Y = 17;
	private static final int TEXT_X = 16;
	private static final int TEXT_Y = 8;
	private static final int TEXT_WIDTH = 96;
	private static final int TEXT_HEIGHT = 10;
	private static final ResourceLocation IMAGE = EtApis.loadResource("textures/gui/jei/test.png");
	private static final ResourceLocation PIC = EtApis.loadResource("textures/gui/jei/drying/drying.png");
	private static final ResourceLocation ARROW = EtApis.loadResource("textures/gui/jei/drying/arrow.png");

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

	// 输入无底图, 输出保留底图, 中间绘制图片与加工时间; 催化剂由 JEI 在外部单独展示
	private static ModularUI createUI(RecipeHolder<DryingRecipe> holder) {
		DryingRecipe recipe = holder.value();
		UIElement root = new UIElement();
		root.layout((layout) -> {
			layout.width(WIDTH);
			layout.height(HEIGHT);
		});
		ItemSlot input = slot(INPUT_X, INPUT_Y, IngredientIO.INPUT, recipe.getIngredient().getItems());
		input.style((style) -> {
			style.backgroundTexture(IGuiTexture.EMPTY);
		});
		root.addChild(input);
		root.addChild(image());
		root.addChild(arrow());
		root.addChild(timeLabel(recipe));
		root.addChild(slot(OUTPUT_X, OUTPUT_Y, IngredientIO.OUTPUT, recipe.getResult()));
		return ModularUI.of(UI.of(root));
	}

	// 用 LDLib2 纹理组件直接加载单张图片, 不设裁剪区域即使用整图
	private static UIElement image() {
		UIElement image = new UIElement();
		image.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(IMAGE_X);
			layout.top(IMAGE_Y);
			layout.width(32);
			layout.height(32);
		});
		image.style((style) -> {
			style.backgroundTexture(SpriteTexture.of(PIC));
		});
		return image;
	}

	// 第二张图片同样直接加载整图, 使用 test.png 与既有图片并列展示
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

	// 在图片下方居中标注加工时间, 刻数向上取整为秒
	private static Label timeLabel(DryingRecipe recipe) {
		Label label = new Label();
		label.setText(Component.translatable(EtTranKeys.DRYING_TIME, seconds(recipe.getTime())));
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

	// 将刻数向上取整为秒
	private static int seconds(int ticks) {
		return Math.max(0, (ticks + 19) / 20);
	}

	// 提供全部候选物品以支持轮换, 查询与悬停提示
	private static ItemSlot slot(int x, int y, IngredientIO role, ItemStack... choices) {
		ItemSlot slot = new ItemSlot();
		slot.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
		});
		if (choices.length > 0) {
			slot.setItem(choices[0], false);
			slot.xeiRecipeSlot(role, 1.0F, 1, () -> {
				return Arrays.stream(choices);
			});
		}
		return slot;
	}
}