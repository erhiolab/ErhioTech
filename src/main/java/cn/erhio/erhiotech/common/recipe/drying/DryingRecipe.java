package cn.erhio.erhiotech.common.recipe.drying;

import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @author Erhai_lake
 */
@Getter
@AllArgsConstructor
public class DryingRecipe implements Recipe<SingleRecipeInput> {
	private final Ingredient ingredient;
	private final ItemStack result;
	private final int time;

	// 产物只写物品标识, 数量锁定为 1
	private static final Codec<ItemStack> RESULT_CODEC = RecordCodecBuilder.create((instance) -> {
		return instance.group(
				BuiltInRegistries.ITEM.byNameCodec().fieldOf("id").forGetter(ItemStack::getItem)
		).apply(instance, ItemStack::new);
	});

	public static final MapCodec<DryingRecipe> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
		return instance.group(
				Ingredient.MAP_CODEC_NONEMPTY.fieldOf("ingredient").forGetter(DryingRecipe::getIngredient),
				RESULT_CODEC.fieldOf("result").forGetter(DryingRecipe::getResult),
				ExtraCodecs.NON_NEGATIVE_INT.fieldOf("time").forGetter(DryingRecipe::getTime)
		).apply(instance, DryingRecipe::new);
	});

	public static final StreamCodec<RegistryFriendlyByteBuf, DryingRecipe> STREAM_CODEC = StreamCodec.composite(
			Ingredient.CONTENTS_STREAM_CODEC, DryingRecipe::getIngredient,
			ItemStack.STREAM_CODEC, DryingRecipe::getResult,
			ByteBufCodecs.VAR_INT, DryingRecipe::getTime,
			DryingRecipe::new
	);
	// 放置到晾晒架上使用的物品
	public boolean test(ItemStack stack) {
		return ingredient.test(stack);
	}

	// 读取全部晾晒配方, 按标识排序
	public static List<RecipeHolder<DryingRecipe>> all(Level level) {
		RecipeManager manager = level.getRecipeManager();
		List<RecipeHolder<DryingRecipe>> list = new ArrayList(manager.getAllRecipesFor(EtRecipeTypes.DRYING.getRecipeType()));
		list.sort(Comparator.comparing(RecipeHolder::id));
		return list;
	}

	// 取第一个匹配材料的晾晒配方
	public static RecipeHolder<DryingRecipe> find(Level level, ItemStack stack) {
		for (RecipeHolder<DryingRecipe> holder : all(level)) {
			if (holder.value().test(stack)) {
				return holder;
			}
		}
		return null;
	}

	// 晾晒不使用原版合成网格
	@Override
	public boolean matches(SingleRecipeInput input, Level level) {
		return true;
	}

	// 结果只取决于放入了什么
	@Override
	public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) {
		return result.copy();
	}

	// 不受合成格尺寸限制
	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return true;
	}

	// 展示用产物
	@Override
	public ItemStack getResultItem(HolderLookup.Provider provider) {
		return result;
	}

	// 供外部读取材料
	@Override
	public NonNullList<Ingredient> getIngredients() {
		return NonNullList.of(Ingredient.EMPTY, ingredient);
	}

	// 不参与配方手册自动匹配
	@Override
	public boolean isSpecial() {
		return true;
	}

	// 注册的序列化器
	@Override
	public RecipeSerializer<?> getSerializer() {
		return EtRecipeTypes.DRYING.getSerializer();
	}

	// 注册的配方类型
	@Override
	public RecipeType<?> getType() {
		return EtRecipeTypes.DRYING.getRecipeType();
	}
}