package cn.erhio.erhiotech.compat.jei.category.knapping;

import cn.erhio.erhiotech.client.knapping.KnappingGrid;
import cn.erhio.erhiotech.client.knapping.KnappingScreen;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.integration.xei.jei.ModularUIRecipeCategory;
import lombok.Getter;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * JEI 石器打制配方分类
 */
public class KnappingCategory extends ModularUIRecipeCategory<RecipeHolder<KnappingRecipe>> {
	private static final int WIDTH = 154;
	private static final int HEIGHT = 94;
	private static final int BOARD_X = 53;
	private static final int BOARD_Y = 5;
	private static final int BOARD = 56;

	@Getter
	private final IDrawable icon;

	/**
	 * 初始化石器打制分类并使用石锤作为图标
	 *
	 * @param helper JEI 界面助手
	 */
	public KnappingCategory(IGuiHelper helper) {
		super(KnappingCategory::createUI);
		icon = helper.createDrawableItemStack(EtTools.STONE_HAMMER.asStack());
	}

	/**
	 * 提供石器打制配方类型
	 *
	 * @return JEI 石器打制配方类型
	 */
	@Override
	public RecipeType<RecipeHolder<KnappingRecipe>> getRecipeType() {
		return JeiRecipeType.KNAPPING;
	}

	/**
	 * 复用石器打制界面的本地化标题
	 *
	 * @return 配方分类标题
	 */
	@Override
	public Component getTitle() {
		return KnappingScreen.text("title");
	}

	/**
	 * 提供石器打制配方页的宽度
	 *
	 * @return 配方页宽度, 单位为像素
	 */
	@Override
	public int getWidth() {
		return WIDTH;
	}

	/**
	 * 提供石器打制配方页的高度
	 *
	 * @return 配方页高度, 单位为像素
	 */
	@Override
	public int getHeight() {
		return HEIGHT;
	}

	/**
	 * 用 JEI 槽位展示材料, 打制工具和产物
	 *
	 * @param builder JEI 配方布局构建器
	 * @param holder  打制配方条目
	 * @param focuses 当前 JEI 查询焦点
	 */
	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<KnappingRecipe> holder, IFocusGroup focuses) {
		KnappingRecipe recipe = holder.value();
		List<SizedIngredient> materials = recipe.getMaterials();
		for (int index = 0; index < materials.size() && index < 3; index++) {
			builder.addSlot(RecipeIngredientRole.INPUT, 2, 3 + index * 20)
					.addIngredients(materials.get(index).ingredient())
					.setStandardSlotBackground();
		}
		List<KnappingCatalyst> catalysts = recipe.getCatalysts();
		for (int index = 0; index < catalysts.size() && index < 7; index++) {
			builder.addSlot(RecipeIngredientRole.INPUT, 2 + index * 20, 64)
					.addIngredients(catalysts.get(index).getIngredient())
					.setStandardSlotBackground();
		}
		builder.addSlot(RecipeIngredientRole.OUTPUT, 131, 23)
				.addItemStack(recipe.getResult())
				.setOutputSlotBackground();
	}

	/**
	 * 按图样尺寸缩放网格并居中放置
	 *
	 * @param holder 打制配方条目
	 * @return 包含打制图样的 LDLib2 界面
	 */
	private static ModularUI createUI(RecipeHolder<KnappingRecipe> holder) {
		KnappingRecipe recipe = holder.value();
		UIElement root = createRoot(recipe);
		int span = Math.max(1, Math.max(recipe.getWidth(), recipe.getHeight()));
		int step = Math.clamp(BOARD / span, 1, 8);
		int gridX = BOARD_X + (BOARD - step * recipe.getWidth()) / 2;
		int gridY = BOARD_Y + (BOARD - step * recipe.getHeight()) / 2;
		root.addChild(new KnappingGrid(recipe, step, gridX, gridY));
		return ModularUI.of(UI.of(root));
	}

	/**
	 * 创建指定尺寸的配方信息区域
	 *
	 * @param recipe 打制配方
	 * @return 配方页根元素
	 */
	private static @NonNull UIElement createRoot(KnappingRecipe recipe) {
		UIElement root = new KnappingInfoElement(recipe);
		root.layout((style) -> {
			style.width(WIDTH);
			style.height(HEIGHT);
		});
		return root;
	}
}