package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.tags.EtBlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class EtToolTiers {
	public static final Tier FLINT;

	static {
		FLINT = new SimpleTier(
				EtBlockTags.INCORRECT_FOR_FLINT_TOOL,
				25,
				2.5F,
				0,
				5,
				() -> {
					return Ingredient.of(EtItems.FLINT_FLAKE);
				}
		);
	}
}