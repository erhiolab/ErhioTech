package cn.erhio.erhiotech.common.recipe.knapping;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * @author Erhai_lake
 */
@Getter
@AllArgsConstructor
public class KnappingCatalyst {
	public static final Codec<KnappingCatalyst> CODEC = RecordCodecBuilder.create((instance) -> {
		return instance.group(
				Ingredient.MAP_CODEC_NONEMPTY.forGetter(KnappingCatalyst::getIngredient),
				ExtraCodecs.POSITIVE_INT.optionalFieldOf("count", 1).forGetter(KnappingCatalyst::getCount),
				ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("tolerance", 0).forGetter(KnappingCatalyst::getTolerance)
		).apply(instance, KnappingCatalyst::new);
	});
	public static final StreamCodec<RegistryFriendlyByteBuf, KnappingCatalyst> STREAM_CODEC = StreamCodec.composite(
			Ingredient.CONTENTS_STREAM_CODEC, KnappingCatalyst::getIngredient,
			ByteBufCodecs.VAR_INT, KnappingCatalyst::getCount,
			ByteBufCodecs.VAR_INT, KnappingCatalyst::getTolerance,
			KnappingCatalyst::new
	);

	private final Ingredient ingredient;
	private final int count;
	private final int tolerance;

	// 主手物品是否匹配该催化剂
	public boolean test(ItemStack stack) {
		return ingredient.test(stack);
	}
}