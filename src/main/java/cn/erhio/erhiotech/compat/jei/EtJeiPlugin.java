package cn.erhio.erhiotech.compat.jei;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import cn.erhio.erhiotech.compat.jei.api.JeiRecipeType;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/**
 * @author Erhai_lake
 */
@JeiPlugin
public class EtJeiPlugin implements IModPlugin {
	@Override
	public ResourceLocation getPluginUid() {
		return EtApis.loadResource("jei_plugin");
	}

	// 仅在 JEI 加载时创建分类
	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		IJeiHelpers helpers = registration.getJeiHelpers();
		IGuiHelper helper = helpers.getGuiHelper();

		registration.addRecipeCategories(new KnappingCategory(helper));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		registration.addRecipes(JeiRecipeType.KNAPPING, List.of(KnappingPattern.values()));
	}
}