package cn.erhio.erhiotech.common.recipe.drying;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class DryingSerializer implements RecipeSerializer<DryingRecipe> {
	// 由 JSON 还原配方
	@Override
	public MapCodec<DryingRecipe> codec() {
		return DryingRecipe.CODEC;
	}

	// 客户端同步用的网络编码
	@Override
	public StreamCodec<RegistryFriendlyByteBuf, DryingRecipe> streamCodec() {
		return DryingRecipe.STREAM_CODEC;
	}
}