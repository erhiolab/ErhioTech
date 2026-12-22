package cn.erhio.erhiotech.compat.jei;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.client.KnappingGrid;
import cn.erhio.erhiotech.client.KnappingScreen;
import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import cn.erhio.erhiotech.tags.EtItemTags;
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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;

/**
 * @author Erhai_lake
 */
public class KnappingCategory extends ModularUIRecipeCategory<KnappingPattern> {
	private static final int WIDTH = 154;
	private static final int HEIGHT = 94;

	@Getter
	private final IDrawable icon;

	public KnappingCategory(IGuiHelper helper) {
		super(KnappingCategory::createUI);
		icon = helper.createDrawableItemStack(EtTools.STONE_HAMMER.asStack());
	}

	@Override
	public RecipeType<KnappingPattern> getRecipeType() {
		return JeiRecipeType.KNAPPING;
	}

	@Override
	public ResourceLocation getRegistryName(KnappingPattern pattern) {
		return EtApis.loadResource("knapping/" + pattern.getOutput().getId().getPath());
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
	private static ModularUI createUI(KnappingPattern pattern) {
		UIElement root = createRoot();
		root.addChild(new KnappingGrid(pattern, 8, 53, 5));
		ItemStack[] pieces = Ingredient.of(EtItemTags.STONE_PIECES).getItems();
		for (int index = 0; index < pattern.getCost(); index++) {
			root.addChild(slot(2 + index % 2 * 19, 3 + index / 2 * 19, IngredientIO.INPUT, pieces));
		}
		root.addChild(slot(11, 45, IngredientIO.INPUT, EtItems.FLINT_FLAKE.asStack(), EtTools.STONE_HAMMER.asStack()));
		root.addChild(slot(131, 23, IngredientIO.OUTPUT, pattern.getOutput().asStack()));
		return ModularUI.of(UI.of(root));
	}

	private static @NonNull UIElement createRoot() {
		UIElement root = new UIElement() {
			@Override
			public void drawBackgroundTexture(GUIContext context) {
				GuiGraphics graphics = context.graphics;
				Font font = Minecraft.getInstance().font;

				graphics.drawString(font, "→", 114, 28, 0xFF38332B, false);
				graphics.drawString(font, KnappingScreen.text("jei"), 2, 68, 0xFF38332B, false);
				graphics.drawString(font, KnappingScreen.text("tools"), 2, 81, 0xFF38332B, false);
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