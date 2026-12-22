package cn.erhio.erhiotech.compat.jei.category;

import cn.erhio.erhiotech.client.KnappingGrid;
import cn.erhio.erhiotech.client.KnappingScreen;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingCatalyst;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ItemSlot;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.integration.xei.IngredientIO;
import com.lowdragmc.lowdraglib2.integration.xei.jei.ModularUIRecipeCategory;
import dev.vfyjxf.taffy.style.TaffyPosition;
import lombok.Getter;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.List;

/**
 * @author Erhai_lake
 */
public class KnappingCategory extends ModularUIRecipeCategory<RecipeHolder<KnappingRecipe>> {
	private static final int WIDTH = 154;
	private static final int HEIGHT = 94;
	private static final int BOARD_X = 53;
	private static final int BOARD_Y = 5;
	private static final int BOARD = 56;

	@Getter
	private final IDrawable icon;

	public KnappingCategory(IGuiHelper helper) {
		super(KnappingCategory::createUI);
		icon = helper.createDrawableItemStack(EtTools.STONE_HAMMER.asStack());
	}

	@Override
	public RecipeType<RecipeHolder<KnappingRecipe>> getRecipeType() {
		return JeiRecipeType.KNAPPING;
	}

	@Override
	public Component getTitle() {
		return KnappingScreen.text("title");
	}

	@Override
	public int getWidth() {
		return WIDTH;
	}

	@Override
	public int getHeight() {
		return HEIGHT;
	}

	// 复用打制轮廓, 将物品槽交给 LDLib2 绑定到 JEI
	private static ModularUI createUI(RecipeHolder<KnappingRecipe> holder) {
		KnappingRecipe recipe = holder.value();
		UIElement root = createRoot(recipe);
		int span = Math.max(1, Math.max(recipe.getWidth(), recipe.getHeight()));
		int step = Math.clamp(BOARD / span, 1, 8);
		int gridX = BOARD_X + (BOARD - step * recipe.getWidth()) / 2;
		int gridY = BOARD_Y + (BOARD - step * recipe.getHeight()) / 2;
		root.addChild(new KnappingGrid(recipe, step, gridX, gridY));
		List<SizedIngredient> materials = recipe.getMaterials();
		for (int index = 0; index < materials.size() && index < 3; index++) {
			root.addChild(slot(2, 3 + index * 20, IngredientIO.INPUT, materials.get(index).getItems()));
		}
		List<KnappingCatalyst> catalysts = recipe.getCatalysts();
		for (int index = 0; index < catalysts.size() && index < 7; index++) {
			root.addChild(slot(2 + index * 20, 64, IngredientIO.INPUT, catalysts.get(index).getIngredient().getItems()));
		}
		root.addChild(slot(131, 23, IngredientIO.OUTPUT, recipe.getResult()));
		return ModularUI.of(UI.of(root));
	}

	private static @NonNull UIElement createRoot(KnappingRecipe recipe) {
		UIElement root = new UIElement() {
			@Override
			public void drawBackgroundTexture(GUIContext context) {
				GuiGraphics graphics = context.graphics;
				Font font = Minecraft.getInstance().font;

				graphics.drawString(font, "→", 114, 28, 0xFF38332B, false);
				graphics.drawString(font, KnappingScreen.text("jei"), 2, 82, 0xFF38332B, false);
				List<SizedIngredient> materials = recipe.getMaterials();
				for (int index = 0; index < materials.size() && index < 3; index++) {
					graphics.drawString(font, "×" + materials.get(index).count(), 20, 7 + index * 20, 0xFF38332B, false);
				}
			}
		};
		root.layout((layout) -> {
			layout.width(WIDTH);
			layout.height(HEIGHT);
		});
		return root;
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