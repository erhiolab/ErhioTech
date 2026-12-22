package cn.erhio.erhiotech.common.recipe.knapping;

import cn.erhio.erhiotech.common.register.EtRecipeTypes;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * @author Erhai_lake
 */
@Getter
public class KnappingRecipe implements Recipe<SingleRecipeInput> {
	// 用料允许单条或数组
	private static final Codec<List<SizedIngredient>> MATERIAL_CODEC = Codec.either(SizedIngredient.FLAT_CODEC, SizedIngredient.FLAT_CODEC.listOf())
			.xmap((either) -> {
				List<SizedIngredient> list = new ArrayList<>();
				either.ifLeft(list::add);
				either.ifRight(list::addAll);
				return list;
			}, (list) -> {
				return Either.right(list);
			});

	public static final MapCodec<KnappingRecipe> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
		return instance.group(
				Codec.STRING.listOf().fieldOf("pattern").forGetter(KnappingRecipe::getPattern),
				KnappingCatalyst.CODEC.listOf().fieldOf("catalyst").forGetter(KnappingRecipe::getCatalysts),
				MATERIAL_CODEC.fieldOf("material").forGetter(KnappingRecipe::getMaterials),
				ItemStack.STRICT_CODEC.fieldOf("result").forGetter(KnappingRecipe::getResult)
		).apply(instance, KnappingRecipe::new);
	});

	public static final StreamCodec<RegistryFriendlyByteBuf, KnappingRecipe> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), KnappingRecipe::getPattern,
			KnappingCatalyst.STREAM_CODEC.apply(ByteBufCodecs.list()), KnappingRecipe::getCatalysts,
			SizedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()), KnappingRecipe::getMaterials,
			ItemStack.STREAM_CODEC, KnappingRecipe::getResult,
			KnappingRecipe::new
	);

	private final List<String> pattern;
	private final List<KnappingCatalyst> catalysts;
	private final List<SizedIngredient> materials;
	private final ItemStack result;
	private final int width;
	private final int height;
	private final BitSet outline;

	// 由图样行推出尺寸与保留轮廓
	public KnappingRecipe(List<String> pattern, List<KnappingCatalyst> catalysts, List<SizedIngredient> materials, ItemStack result) {
		this.pattern = List.copyOf(pattern);
		this.catalysts = List.copyOf(catalysts);
		this.materials = List.copyOf(materials);
		this.result = result;

		width = pattern.stream().mapToInt(String::length).max().orElse(0);
		height = pattern.size();
		outline = new BitSet(width * height);

		for (int row = 0; row < pattern.size(); row++) {
			String line = pattern.get(row);
			for (int column = 0; column < line.length(); column++) {
				if (line.charAt(column) == '#') {
					outline.set(row * width + column);
				}
			}
		}
	}

	// 开工前全部格子都还在
	public BitSet createMask() {
		BitSet mask = new BitSet(width * height);
		mask.set(0, width * height);
		return mask;
	}

	// 只允许从四边或相邻缺口落锤
	public boolean exposed(BitSet mask, int index) {
		if (!mask.get(index)) {
			return false;
		}

		int row = index / width;
		int column = index % width;

		if (row == 0 || row == height - 1 || column == 0 || column == width - 1) {
			return true;
		}
		return !mask.get(index - 1) || !mask.get(index + 1) || !mask.get(index - width) || !mask.get(index + width);
	}

	public int remaining(BitSet mask) {
		BitSet left = new BitSet();
		left.or(mask);
		left.andNot(outline);
		return left.cardinality();
	}

	// 取首个匹配主手物品的催化剂
	public KnappingCatalyst getCatalyst(ItemStack tool) {
		for (KnappingCatalyst catalyst : catalysts) {
			if (catalyst.test(tool)) {
				return catalyst;
			}
		}
		return null;
	}

	// 读取全部打制配方, 按标识排序
	public static List<RecipeHolder<KnappingRecipe>> all(Level level) {
		RecipeManager manager = level.getRecipeManager();
		List<RecipeHolder<KnappingRecipe>> list = new ArrayList<>(manager.getAllRecipesFor(EtRecipeTypes.KNAPPING.getRecipeType()));
		list.sort(Comparator.comparing(RecipeHolder::id));
		return list;
	}

	// 按键查找打制配方
	public static RecipeHolder<KnappingRecipe> find(Level level, ResourceLocation id) {
		Optional<RecipeHolder<?>> holder = level.getRecipeManager().byKey(id);

		if (holder.isEmpty() || !(holder.get().value() instanceof KnappingRecipe recipe)) {
			return null;
		}
		return new RecipeHolder<>(holder.get().id(), recipe);
	}

	// 筛选主手物品可作催化剂的配方
	public static List<RecipeHolder<KnappingRecipe>> collect(Level level, ItemStack tool) {
		List<RecipeHolder<KnappingRecipe>> list = new ArrayList<>();

		for (RecipeHolder<KnappingRecipe> holder : all(level)) {
			if (holder.value().getCatalyst(tool) != null) {
				list.add(holder);
			}
		}
		return list;
	}

	// 打制不使用原版合成网格
	@Override
	public boolean matches(SingleRecipeInput input, Level level) {
		return true;
	}

	// 结果只取决于敲掉的格子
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

	// 供外部读取用料
	@Override
	public NonNullList<Ingredient> getIngredients() {
		NonNullList<Ingredient> list = NonNullList.create();
		for (SizedIngredient material : materials) {
			list.add(material.ingredient());
		}
		return list;
	}

	// 不参与配方手册自动匹配
	@Override
	public boolean isSpecial() {
		return true;
	}

	// 注册的序列化器
	@Override
	public RecipeSerializer<?> getSerializer() {
		return EtRecipeTypes.KNAPPING.getSerializer();
	}

	// 注册的配方类型
	@Override
	public RecipeType<?> getType() {
		return EtRecipeTypes.KNAPPING.getRecipeType();
	}
}