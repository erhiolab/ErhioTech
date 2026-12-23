package cn.erhio.erhiotech.compat.jei;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import cn.erhio.erhiotech.compat.jei.category.knapping.KnappingCategory;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * @author Erhai_lake
 */
@JeiPlugin
public class EtJeiPlugin implements IModPlugin {
	@Override
	public ResourceLocation getPluginUid() {
		return EtApis.loadResource("jei_plugin");
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		IJeiHelpers helpers = registration.getJeiHelpers();
		IGuiHelper helper = helpers.getGuiHelper();

		registration.addRecipeCategories(new KnappingCategory(helper));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		Level level = Minecraft.getInstance().level;
		if (level == null) {
			return;
		}
		registration.addRecipes(JeiRecipeType.KNAPPING, KnappingRecipe.all(level));
	}
}