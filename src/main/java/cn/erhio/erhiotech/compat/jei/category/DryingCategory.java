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
 * JEI 晾晒配方分类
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

	/**
	 * 初始化晾晒配方分类并使用晾晒架作为图标
	 *
	 * @param helper JEI 界面助手
	 */
	public DryingCategory(IGuiHelper helper) {
		super(DryingCategory::createUI);
		icon = helper.createDrawableItemStack(FunctionalBlocks.DRYING_RACK.asStack());
	}

	/**
	 * 提供晾晒配方类型
	 *
	 * @return JEI 晾晒配方类型
	 */
	@Override
	public RecipeType<RecipeHolder<DryingRecipe>> getRecipeType() {
		return JeiRecipeType.DRYING;
	}

	/**
	 * 使用晾晒架的本地化名称作为分类标题
	 *
	 * @return 配方分类标题
	 */
	@Override
	public Component getTitle() {
		return FunctionalBlocks.DRYING_RACK.get().getName();
	}

	/**
	 * 提供晾晒配方页的宽度
	 *
	 * @return 配方页宽度, 单位为像素
	 */
	@Override
	public int getWidth() {
		return WIDTH;
	}

	/**
	 * 提供晾晒配方页的高度
	 *
	 * @return 配方页高度, 单位为像素
	 */
	@Override
	public int getHeight() {
		return HEIGHT;
	}

	/**
	 * 设置输入和产物槽, 产物槽使用 JEI 默认底图
	 *
	 * @param builder JEI 配方布局构建器
	 * @param holder  晾晒配方条目
	 * @param focuses 当前 JEI 查询焦点
	 */
	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<DryingRecipe> holder, IFocusGroup focuses) {
		DryingRecipe recipe = holder.value();
		builder.addSlot(RecipeIngredientRole.INPUT, INPUT_X, INPUT_Y)
				.addIngredients(recipe.getIngredient());
		builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y)
				.addItemStack(recipe.getResult())
				.setOutputSlotBackground();
	}

	/**
	 * 先绘制晾晒图案, 使输入物品显示在图案上方
	 *
	 * @param recipe          晾晒配方条目
	 * @param recipeSlotsView 配方槽位视图
	 * @param guiGraphics     界面绘制上下文
	 * @param mouseX          鼠标相对配方页的横坐标
	 * @param mouseY          鼠标相对配方页的纵坐标
	 */
	@Override
	public void draw(RecipeHolder<DryingRecipe> recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
		PICTURE.draw(guiGraphics, (float) mouseX, (float) mouseY, IMAGE_X, IMAGE_Y, PICTURE_SIZE, PICTURE_SIZE, 0.0F);
		guiGraphics.flush();
	}

	/**
	 * 加载整张箭头贴图并放在输入与产物之间
	 *
	 * @return 箭头界面元素
	 */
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

	/**
	 * 创建居中显示的晾晒时间标签
	 *
	 * @param recipe 晾晒配方
	 * @return 以秒为单位的时间标签
	 */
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

	/**
	 * 在 LDLib2 界面中布置箭头与晾晒时间
	 *
	 * @param holder 晾晒配方条目
	 * @return 配方页的 LDLib2 界面
	 */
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

	/**
	 * 将晾晒所需游戏刻数向上取整为秒
	 *
	 * @param ticks 配方所需游戏刻数
	 * @return 非负的晾晒秒数
	 */
	private static int seconds(int ticks) {
		return Math.max(0, (ticks + 19) / 20);
	}
}