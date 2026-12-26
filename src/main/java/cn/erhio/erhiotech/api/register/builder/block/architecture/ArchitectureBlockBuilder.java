package cn.erhio.erhiotech.api.register.builder.block.architecture;

import cn.erhio.erhiotech.api.block.architecture.ArchitectureBlock;
import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.erhio.erhiotech.api.register.builder.block.EtBlockBuilder;
import cn.erhio.erhiotech.api.register.builder.item.EtItemBuilder;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.utils.block.IMiningType;
import com.tterrag.registrate.builders.AbstractBuilder;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.BuilderCallback;
import com.tterrag.registrate.util.CreativeModeTabModifier;
import com.tterrag.registrate.util.DataIngredient;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;
import top.matcha.material_core.common.material.IMiningLevel;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 建筑方块构建器, 一次注册完整方块与可选的台阶/楼梯/墙变体
 */
public class ArchitectureBlockBuilder<T extends ArchitectureBlock> extends AbstractBuilder<Block, T, EtRegistrate, ArchitectureBlockBuilder<T>> {
	/**
	 * 所属注册表
	 */
	private final EtRegistrate registrate;

	/**
	 * 方块工厂
	 */
	private final NonNullFunction<BlockBehaviour.Properties, T> factory;

	/**
	 * 叠加到全部方块的属性
	 */
	private NonNullUnaryOperator<BlockBehaviour.Properties> propertiesModifier;

	/**
	 * 共用贴图
	 */
	@Nullable
	private ResourceLocation texture;

	/**
	 * 完整方块英文名
	 */
	@Nullable
	private String langName;

	/**
	 * 物品栏
	 */
	private ResourceKey<CreativeModeTab> tab;

	/**
	 * 物品栏修饰器
	 */
	@Nullable
	private Consumer<CreativeModeTabModifier> tabModifier;

	/**
	 * 是否注册台阶
	 */
	private boolean slab;

	/**
	 * 是否注册楼梯
	 */
	private boolean stairs;

	/**
	 * 是否注册墙
	 */
	private boolean wall;

	/**
	 * 挖掘工具类型
	 */
	@Nullable
	private IMiningType toolType;

	/**
	 * 挖掘等级
	 */
	@Nullable
	private IMiningLevel toolLevel;

	public ArchitectureBlockBuilder(EtRegistrate registrate, String name, BuilderCallback callback, NonNullFunction<BlockBehaviour.Properties, T> factory) {
		super(registrate, registrate, name, callback, Registries.BLOCK);
		this.registrate = registrate;
		this.factory = factory;
		propertiesModifier = NonNullUnaryOperator.identity();
		tab = EtCreativeTabs.MAIN.getKey();
	}

	/**
	 * 设置全部变体共用的贴图
	 *
	 * @param texture 贴图完整路径
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> texture(ResourceLocation texture) {
		this.texture = texture;
		return this;
	}

	/**
	 * 叠加全部变体的方块属性
	 *
	 * @param properties 属性修饰器
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> properties(NonNullUnaryOperator<BlockBehaviour.Properties> properties) {
		propertiesModifier = propertiesModifier.andThen(properties);
		return this;
	}

	/**
	 * 设置物品栏并附加放入修饰器
	 *
	 * @param tab      物品栏
	 * @param modifier 物品栏修饰器
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> tab(ResourceKey<CreativeModeTab> tab, Consumer<CreativeModeTabModifier> modifier) {
		this.tab = tab;
		tabModifier = modifier;
		return this;
	}

	/**
	 * 设置物品栏
	 *
	 * @param tab 物品栏
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> tab(ResourceKey<CreativeModeTab> tab) {
		this.tab = tab;
		tabModifier = null;
		return this;
	}

	/**
	 * 设置完整方块的英文名, 变体自动追加后缀
	 *
	 * @param langName 英文名
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> lang(String langName) {
		this.langName = langName;
		return this;
	}

	/**
	 * 同时注册台阶变体
	 *
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> slab() {
		slab = true;
		return this;
	}

	/**
	 * 同时注册楼梯变体
	 *
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> stairs() {
		stairs = true;
		return this;
	}

	/**
	 * 同时注册墙变体
	 *
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> wall() {
		wall = true;
		return this;
	}

	/**
	 * 设置挖掘工具类型
	 *
	 * @param type 工具类型
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> toolType(IMiningType type) {
		toolType = Objects.requireNonNull(type, "type");
		return this;
	}

	/**
	 * 设置挖掘等级
	 *
	 * @param level 挖掘等级
	 * @return 当前构建器
	 */
	public ArchitectureBlockBuilder<T> toolLevel(IMiningLevel level) {
		toolLevel = Objects.requireNonNull(level, "level");
		return this;
	}

	/**
	 * 组合注册接管条目创建, 不使用父类的单条目流程
	 *
	 * @return 不会返回
	 */
	@Override
	protected T createEntry() {
		throw new IllegalStateException("Architecture blocks are registered as a group: " + getName());
	}

	/**
	 * 注册完整方块与已启用的变体
	 *
	 * @return 建筑方块注册项
	 */
	@Override
	public ArchitectureEntry<T> register() {
		if (texture == null) {
			throw new IllegalStateException("No texture has been set: " + getName());
		}

		BlockEntry<T> full = registerFull();
		BlockEntry<SlabBlock> slabEntry = slab ? registerSlab(full) : null;
		BlockEntry<StairBlock> stairsEntry = stairs ? registerStairs(full) : null;
		BlockEntry<WallBlock> wallEntry = wall ? registerWall(full) : null;
		return new ArchitectureEntry<>(getOwner(), full, slabEntry, stairsEntry, wallEntry);
	}

	/**
	 * 注册完整方块
	 *
	 * @return 完整方块注册项
	 */
	private BlockEntry<T> registerFull() {
		String path = getName();
		EtBlockBuilder<T, EtRegistrate> builder = registrate.block(path, factory);
		applyProperties(builder);
		builder.blockstate((context, provider) -> {
			provider.simpleBlock(context.get(), provider.models().cubeAll(context.getName(), texture));
		});
		applyMining(builder);
		if (langName != null) {
			builder.lang(langName);
		}
		EtItemBuilder<BlockItem, BlockBuilder<T, EtRegistrate>> item = builder.item();
		item.model(ItemModelGen.withModel("block/" + path));
		applyTab(item);
		item.build();
		return builder.register();
	}

	/**
	 * 注册台阶变体
	 *
	 * @param full 完整方块
	 * @return 台阶注册项
	 */
	private BlockEntry<SlabBlock> registerSlab(BlockEntry<T> full) {
		String path = getName() + "_slab";
		EtBlockBuilder<SlabBlock, EtRegistrate> builder = registrate.block(path, SlabBlock::new);
		applyProperties(builder);
		builder.blockstate((context, provider) -> {
			provider.slabBlock(context.get(), provider.modLoc("block/" + getName()), texture);
		});
		builder.loot((tables, block) -> {
			tables.add(block, tables.createSlabItemTable(block));
		});
		builder.tag(BlockTags.SLABS);
		applyMining(builder);
		if (langName != null) {
			builder.lang(langName + " Slab");
		}
		builder.recipe((context, provider) -> {
			provider.slab(DataIngredient.items(full.get()), RecipeCategory.BUILDING_BLOCKS, context, null, true);
		});
		EtItemBuilder<BlockItem, BlockBuilder<SlabBlock, EtRegistrate>> item = builder.item();
		item.model(ItemModelGen.withModel("block/" + path));
		applyTab(item);
		item.build();
		return builder.register();
	}

	/**
	 * 注册楼梯变体
	 *
	 * @param full 完整方块
	 * @return 楼梯注册项
	 */
	private BlockEntry<StairBlock> registerStairs(BlockEntry<T> full) {
		String path = getName() + "_stairs";
		EtBlockBuilder<StairBlock, EtRegistrate> builder = registrate.block(path, (properties) -> {
			return new StairBlock(full.get().defaultBlockState(), properties);
		});
		applyProperties(builder);
		builder.blockstate((context, provider) -> {
			provider.stairsBlock(context.get(), texture);
		});
		builder.tag(BlockTags.STAIRS);
		applyMining(builder);
		if (langName != null) {
			builder.lang(langName + " Stairs");
		}
		builder.recipe((context, provider) -> {
			provider.stairs(
					DataIngredient.items(full.get()),
					RecipeCategory.BUILDING_BLOCKS,
					context,
					null,
					true
			);
		});
		EtItemBuilder<BlockItem, BlockBuilder<StairBlock, EtRegistrate>> item = builder.item();
		item.model(ItemModelGen.withModel("block/" + path));
		applyTab(item);
		item.build();
		return builder.register();
	}

	/**
	 * 注册墙变体
	 *
	 * @param full 完整方块
	 * @return 墙注册项
	 */
	private BlockEntry<WallBlock> registerWall(BlockEntry<T> full) {
		String path = getName() + "_wall";
		EtBlockBuilder<WallBlock, EtRegistrate> builder = registrate.block(path, WallBlock::new);
		applyProperties(builder);
		builder.blockstate((context, provider) -> {
			provider.wallBlock(context.get(), texture);
			provider.models().wallInventory(path + "_inventory", texture);
		});
		builder.tag(BlockTags.WALLS);
		applyMining(builder);
		if (langName != null) {
			builder.lang(langName + " Wall");
		}
		builder.recipe((context, provider) -> {
			provider.wall(DataIngredient.items(full.get()), RecipeCategory.BUILDING_BLOCKS, context);
		});
		EtItemBuilder<BlockItem, BlockBuilder<WallBlock, EtRegistrate>> item = builder.item();
		item.model(ItemModelGen.withModel("block/" + path + "_inventory"));
		applyTab(item);
		item.build();
		return builder.register();
	}

	/**
	 * 将属性修饰器应用到方块构建器
	 *
	 * @param builder 方块构建器
	 * @param <B>     方块类型
	 */
	private <B extends Block> void applyProperties(EtBlockBuilder<B, EtRegistrate> builder) {
		builder.properties(propertiesModifier);
	}

	/**
	 * 追加挖掘标签并要求正确工具
	 *
	 * @param builder 方块构建器
	 * @param <B>     方块类型
	 */
	private <B extends Block> void applyMining(EtBlockBuilder<B, EtRegistrate> builder) {
		TagKey<Block> typeTag = toolType == null ? null : toolType.tag();
		TagKey<Block> levelTag = toolLevel == null ? null : toolLevel.tag();
		if (typeTag == null && levelTag == null) {
			return;
		}

		if (typeTag != null) {
			builder.tag(typeTag);
		}
		if (levelTag != null) {
			builder.tag(levelTag);
		}
		builder.properties((properties) -> {
			return properties.requiresCorrectToolForDrops();
		});
	}

	/**
	 * 将物品放入物品栏
	 *
	 * @param item 物品构建器
	 * @param <I>  物品类型
	 * @param <P>  父构建器类型
	 */
	private <I extends Item, P> void applyTab(EtItemBuilder<I, P> item) {
		if (tabModifier == null) {
			item.tab(tab);
		} else {
			item.tab(tab, tabModifier);
		}
	}
}