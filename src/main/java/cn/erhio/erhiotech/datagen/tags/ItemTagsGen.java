package cn.erhio.erhiotech.datagen.tags;

import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.tterrag.registrate.providers.RegistrateItemTagsProvider;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

public class ItemTagsGen {
	public static void addItemTags(RegistrateItemTagsProvider provider) {
		provider.addTag(EtItemTags.PLANK_AXES)
				.add(EtTools.FLINT_AXE.get())
				.add(EtTools.STONE_AXE.get());

		provider.addTag(EtItemTags.STONE_PIECES)
				.add(EtItems.COBBLESTONE_PIECE.get())
				.add(EtItems.ANDESITE_PIECE.get())
				.add(EtItems.BASALT_PIECE.get())
				.add(EtItems.DIORITE_PIECE.get())
				.add(EtItems.GRANITE_PIECE.get())
				.add(EtItems.DEEPSLATE_PIECE.get());

		EtTools.HIDDEN_VANILLA_TOOLS.forEach(provider.addTag(EtItemTags.HIDDEN_FROM_RECIPE_VIEWERS)::add);

		provider.addTag(Tags.Items.STRINGS)
				.add(EtItems.GRASS_ROPE.get());

		provider.addTag(EtItemTags.FLINTS)
				.add(Items.FLINT);
	}
}