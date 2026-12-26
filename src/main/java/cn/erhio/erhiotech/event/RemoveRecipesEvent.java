package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.config.CommonConfigs;
import cn.erhio.erhiotech.config.common.RecipeRemoveConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RecipesUpdatedEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 移除指定的配方
 */
@EventBusSubscriber(modid = ErhioTech.MODID, value = {
		Dist.CLIENT,
		Dist.DEDICATED_SERVER
})
public class RemoveRecipesEvent {
	/**
	 * 服务器启动时加载配置
	 *
	 * @param event 事件
	 */
	@SubscribeEvent
	public static void onServerStarting(ServerStartingEvent event) {
		CommonConfigs.RECIPE_REMOVE.reload();
	}

	/**
	 * 当配方更新时, 移除指定的配方
	 *
	 * @param event 事件
	 */
	@SubscribeEvent
	public static void onRecipesUpdated(RecipesUpdatedEvent event) {
		removeRecipes(event.getRecipeManager());
	}

	/**
	 * 服务器启动时, 移除指定的配方
	 *
	 * @param event 事件
	 */
	@SubscribeEvent
	public static void onServerStarted(ServerStartedEvent event) {
		removeRecipes(event.getServer().getRecipeManager());
	}

	/**
	 * 移除指定的配方
	 *
	 * @param recipeManager 配方管理器
	 */
	private static void removeRecipes(RecipeManager recipeManager) {
		RecipeRemoveConfig config = CommonConfigs.RECIPE_REMOVE;
		Set<String> modsToRemove = config.getModIds();
		Set<ResourceLocation> recipesToRemove = config.getRecipeIds();

		// 如果配置为空, 不需要进行处理
		if (modsToRemove.isEmpty() && recipesToRemove.isEmpty()) {
			return;
		}

		Collection<RecipeHolder<?>> allRecipes = recipeManager.getRecipes();
		int originalSize = allRecipes.size();

		Collection<RecipeHolder<?>> recipesToKeep = allRecipes.stream()
				.filter((holder) -> {
					ResourceLocation id = holder.id();
					return !modsToRemove.contains(id.getNamespace()) && !recipesToRemove.contains(id);
				}).collect(Collectors.toList());

		recipeManager.replaceRecipes(recipesToKeep);

		int removedCount = originalSize - recipesToKeep.size();
	}
}