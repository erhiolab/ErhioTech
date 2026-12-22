package cn.erhio.erhiotech.common.recipe.knapping;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class KnappingSerializer implements RecipeSerializer<KnappingRecipe> {
	// 由 JSON 还原配方
	@Override
	public MapCodec<KnappingRecipe> codec() {
		return KnappingRecipe.CODEC;
	}

	// 客户端同步用的网络编码
	@Override
	public StreamCodec<RegistryFriendlyByteBuf, KnappingRecipe> streamCodec() {
		return KnappingRecipe.STREAM_CODEC;
	}
}