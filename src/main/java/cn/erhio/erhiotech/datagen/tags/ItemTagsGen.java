package cn.erhio.erhiotech.datagen.tags;

import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.tterrag.registrate.providers.RegistrateItemTagsProvider;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

/**
 * 物品标签生成器
 */
public class ItemTagsGen {
	/**
	 * 添加物品标签
	 *
	 * @param provider 物品标签提供器
	 */
	public static void addItemTags(RegistrateItemTagsProvider provider) {
		// 燧石斧和石斧可用于木板合成
		provider.addTag(EtItemTags.PLANK_AXES)
				.add(EtTools.FLINT_AXE.get())
				.add(EtTools.STONE_AXE.get());

		// 用于打制石制工具头的岩石碎块
		provider.addTag(EtItemTags.STONE_PIECES)
				.add(EtItems.COBBLESTONE_PIECE.get())
				.add(EtItems.ANDESITE_PIECE.get())
				.add(EtItems.BASALT_PIECE.get())
				.add(EtItems.DIORITE_PIECE.get())
				.add(EtItems.GRANITE_PIECE.get())
				.add(EtItems.DEEPSLATE_PIECE.get());

		// 在配方查看器中隐藏原版木质和石质工具
		EtTools.HIDDEN_VANILLA_TOOLS.forEach(provider.addTag(EtItemTags.HIDDEN_FROM_RECIPE_VIEWERS)::add);

		// 草绳可用于接受线标签的配方
		provider.addTag(Tags.Items.STRINGS)
				.add(EtItems.GRASS_ROPE.get());

		// 将原版燧石加入通用燧石标签
		provider.addTag(EtItemTags.FLINTS)
				.add(Items.FLINT);
	}
}