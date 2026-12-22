package cn.erhio.erhiotech.compat.jei;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.gameplay.KnappingPattern;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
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
		return EtApis.loadResource("jei");
	}

	// 仅在 JEI 加载时创建分类
	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		registration.addRecipeCategories(new KnappingCategory(registration.getJeiHelpers().getGuiHelper()));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		registration.addRecipes(KnappingCategory.TYPE, List.of(KnappingPattern.values()));
	}
}