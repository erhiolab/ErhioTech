package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.tags.EtBlockTags;
import cn.erhio.erhiotech.tags.EtItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class EtToolTiers {
	public static final Tier FLINT;
	public static final Tier STONE_AXE = stone(100);
	public static final Tier STONE_PICKAXE = stone(110);
	public static final Tier STONE_SHOVEL = stone(85);
	public static final Tier STONE_HOE = stone(90);
	public static final Tier STONE_SWORD = stone(95);

	// 石制工具通过石块修复, 使用原版石级采掘限制
	private static Tier stone(int durability) {
		return new SimpleTier(BlockTags.INCORRECT_FOR_STONE_TOOL, durability, 4.0F, 1.0F, 5, () -> {
			return Ingredient.of(EtItemTags.STONE_PIECES);
		});
	}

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