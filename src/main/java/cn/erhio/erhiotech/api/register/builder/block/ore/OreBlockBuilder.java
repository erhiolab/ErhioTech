package cn.erhio.erhiotech.api.register.builder.block.ore;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.data.tags.TagsBuilder;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.erhio.erhiotech.common.block.ore.OreBlock;
import cn.erhio.erhiotech.common.block.ore.OreType;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import com.tterrag.registrate.builders.AbstractBuilder;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.BuilderCallback;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullBiFunction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;
import top.matcha.material_core.common.material.IMiningLevel;
import top.matcha.material_core.common.material.MiningLevels;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * 矿石方块构建器
 */
public class OreBlockBuilder extends AbstractBuilder<Block, OreBlock, EtRegistrate, OreBlockBuilder> {
	/**
	 * 已配置的矿石变体
	 */
	private final Map<OreType, Variant> variants;

	/**
	 * 所属注册表
	 */
	private final EtRegistrate registrate;

	/**
	 * 方块工厂
	 */
	private final NonNullBiFunction<BlockBehaviour.Properties, OreType, OreBlock> factory;

	/**
	 * 矿石着色
	 */
	private int color;

	/**
	 * 矿石英文名称
	 */
	@Nullable
	private String langName;

	/**
	 * 挖掘等级
	 */
	private IMiningLevel level;

	public OreBlockBuilder(EtRegistrate registrate, String name, BuilderCallback callback, NonNullBiFunction<BlockBehaviour.Properties, OreType, OreBlock> factory) {
		super(registrate, registrate, name, callback, Registries.BLOCK);
		variants = new EnumMap<>(OreType.class);
		this.registrate = registrate;
		this.factory = factory;
		color = 0xFFFFFF;
		level = MiningLevels.WOODEN;
	}

	/**
	 * 设置矿石着色
	 *
	 * @param color 着色颜色
	 * @return 当前构建器
	 */
	public OreBlockBuilder color(int color) {
		this.color = color;
		return this;
	}

	/**
	 * 设置矿石英文名称
	 *
	 * @param langName 英文名称
	 * @return 当前构建器
	 */
	public OreBlockBuilder lang(String langName) {
		this.langName = langName;
		return this;
	}

	/**
	 * 设置挖掘等级
	 *
	 * @param level 挖掘等级
	 * @return 当前构建器
	 */
	public OreBlockBuilder level(IMiningLevel level) {
		this.level = Objects.requireNonNull(level, "level");
		return this;
	}

	/**
	 * 配置石头变体
	 *
	 * @return 当前构建器
	 */
	public OreBlockBuilder stone() {
		return stone(1);
	}

	/**
	 * 配置石头变体
	 *
	 * @param index 贴图序号 (1-12)
	 * @return 当前构建器
	 */
	public OreBlockBuilder stone(int index) {
		return index(OreType.STONE, index);
	}

	/**
	 * 配置石头变体
	 *
	 * @param texture 独立贴图
	 * @return 当前构建器
	 */
	public OreBlockBuilder stoneWithTexture(ResourceLocation texture) {
		return texture(OreType.STONE, texture);
	}

	/**
	 * 配置石头变体
	 *
	 * @param model 独立模型
	 * @return 当前构建器
	 */
	public OreBlockBuilder stoneWithModel(ResourceLocation model) {
		return model(OreType.STONE, model);
	}

	/**
	 * 配置深板岩变体
	 *
	 * @return 当前构建器
	 */
	public OreBlockBuilder deepslate() {
		return deepslate(1);
	}

	/**
	 * 配置深板岩变体
	 *
	 * @param index 贴图序号 (1-12)
	 * @return 当前构建器
	 */
	public OreBlockBuilder deepslate(int index) {
		return index(OreType.DEEPSLATE, index);
	}

	/**
	 * 配置深板岩变体
	 *
	 * @param texture 独立贴图
	 * @return 当前构建器
	 */
	public OreBlockBuilder deepslateWithTexture(ResourceLocation texture) {
		return texture(OreType.DEEPSLATE, texture);
	}

	/**
	 * 配置深板岩变体
	 *
	 * @param model 独立模型
	 * @return 当前构建器
	 */
	public OreBlockBuilder deepslateWithModel(ResourceLocation model) {
		return model(OreType.DEEPSLATE, model);
	}

	/**
	 * 配置下界变体
	 *
	 * @return 当前构建器
	 */
	public OreBlockBuilder nether() {
		return nether(1);
	}

	/**
	 * 配置下界变体
	 *
	 * @param index 贴图序号 (1-12)
	 * @return 当前构建器
	 */
	public OreBlockBuilder nether(int index) {
		return index(OreType.NETHER, index);
	}

	/**
	 * 配置下界变体
	 *
	 * @param texture 独立贴图
	 * @return 当前构建器
	 */
	public OreBlockBuilder netherWithTexture(ResourceLocation texture) {
		return texture(OreType.NETHER, texture);
	}

	/**
	 * 配置下界变体
	 *
	 * @param model 独立模型
	 * @return 当前构建器
	 */
	public OreBlockBuilder netherWithModel(ResourceLocation model) {
		return model(OreType.NETHER, model);
	}

	/**
	 * 配置末地变体
	 *
	 * @return 当前构建器
	 */
	public OreBlockBuilder end() {
		return end(1);
	}

	/**
	 * 配置末地变体
	 *
	 * @param index 贴图序号 (1-12)
	 * @return 当前构建器
	 */
	public OreBlockBuilder end(int index) {
		return index(OreType.END, index);
	}

	/**
	 * 配置末地变体
	 *
	 * @param texture 独立贴图
	 * @return 当前构建器
	 */
	public OreBlockBuilder endWithTexture(ResourceLocation texture) {
		return texture(OreType.END, texture);
	}

	/**
	 * 配置末地变体
	 *
	 * @param model 独立模型
	 * @return 当前构建器
	 */
	public OreBlockBuilder endWithModel(ResourceLocation model) {
		return model(OreType.END, model);
	}

	/**
	 * 创建主变体方块
	 *
	 * @return 主变体方块
	 */
	@Override
	protected OreBlock createEntry() {
		OreType type = primaryType();
		if (type == null) {
			throw new IllegalStateException("No ore variants have been configured: " + getName());
		}

		return factory.apply(BlockBehaviour.Properties.of(), type);
	}

	/**
	 * 注册所有已配置的变体
	 *
	 * @return 矿石注册项
	 */
	@Override
	public OreEntry register() {
		BlockEntry<OreBlock> stone = register(OreType.STONE);
		BlockEntry<OreBlock> deepslate = register(OreType.DEEPSLATE);
		BlockEntry<OreBlock> nether = register(OreType.NETHER);
		BlockEntry<OreBlock> end = register(OreType.END);
		return new OreEntry(getOwner(), primary(stone, deepslate, nether, end), stone, deepslate, nether, end);
	}

	/**
	 * 获取主变体
	 *
	 * @param stone     石头变体
	 * @param deepslate 深板岩变体
	 * @param nether    下界变体
	 * @param end       末地变体
	 * @return 主变体
	 */
	private static BlockEntry<OreBlock> primary(@Nullable BlockEntry<OreBlock> stone, @Nullable BlockEntry<OreBlock> deepslate, @Nullable BlockEntry<OreBlock> nether, @Nullable BlockEntry<OreBlock> end) {
		if (stone != null) {
			return stone;
		}

		if (deepslate != null) {
			return deepslate;
		}

		if (nether != null) {
			return nether;
		}

		if (end != null) {
			return end;
		}

		throw new IllegalStateException("No ore variants have been configured.");
	}

	/**
	 * 获取首个已配置的变体类型
	 *
	 * @return 变体类型
	 */
	@Nullable
	private OreType primaryType() {
		for (OreType type : OreType.values()) {
			if (variants.containsKey(type)) {
				return type;
			}
		}

		return null;
	}

	/**
	 * 注册单个矿石变体
	 *
	 * @param type 矿石类型
	 * @return 方块注册项
	 */
	@Nullable
	private BlockEntry<OreBlock> register(OreType type) {
		Variant variant = variants.get(type);
		if (variant == null) {
			return null;
		}

		String path = blockName(type);
		BlockBuilder<OreBlock, EtRegistrate> builder = registrate.block(path, (properties) -> {
			return factory.apply(properties, type);
		});
		builder.properties((properties) -> {
			return properties.destroyTime(OreBlock.getDestroyTime(type))
					.sound(OreBlock.getSound(type))
					.requiresCorrectToolForDrops();
		});
		builder.blockstate((context, provider) -> {
			provider.simpleBlock(context.get(), model(provider, variant, type, path));
		});
		builder.tag(Tags.Blocks.ORES);
		builder.tag(oreBlockTag());
		TagKey<Block> groundTag = groundBlockTag(type);
		if (groundTag != null) {
			builder.tag(groundTag);
		}
		builder.tag(BlockTags.MINEABLE_WITH_PICKAXE);
		TagKey<Block> levelTag = level.tag();
		if (levelTag != null) {
			builder.tag(levelTag);
		}
		ItemBuilder<BlockItem, BlockBuilder<OreBlock, EtRegistrate>> item = builder.item();
		item.tab(EtCreativeTabs.MAIN.getKey());
		item.tag(Tags.Items.ORES);
		item.tag(oreItemTag());
		TagKey<Item> groundItemTag = groundItemTag(type);
		if (groundItemTag != null) {
			item.tag(groundItemTag);
		}
		if (!variant.independent()) {
			item.color(() -> {
				return () -> {
					return (stack, tintIndex) -> {
						return color;
					};
				};
			});
		}
		item.build();

		if (langName != null) {
			builder.lang(langName(type));
		}

		if (!variant.independent()) {
			builder.color(() -> {
				return () -> {
					return (state, getter, pos, tintIndex) -> {
						return color;
					};
				};
			});
		}

		return builder.register();
	}

	/**
	 * 获取矿石方块标签
	 *
	 * @return 方块标签
	 */
	private TagKey<Block> oreBlockTag() {
		return TagsBuilder.block("ores/" + getName()).common();
	}

	/**
	 * 获取矿石物品标签
	 *
	 * @return 物品标签
	 */
	private TagKey<Item> oreItemTag() {
		return TagsBuilder.item("ores/" + getName()).common();
	}

	/**
	 * 获取变体对应的宿主方块标签
	 *
	 * @param type 矿石类型
	 * @return 方块标签
	 */
	@Nullable
	private static TagKey<Block> groundBlockTag(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return Tags.Blocks.ORES_IN_GROUND_DEEPSLATE;
		}

		if (type.is(OreType.NETHER)) {
			return Tags.Blocks.ORES_IN_GROUND_NETHERRACK;
		}

		if (type.is(OreType.STONE)) {
			return Tags.Blocks.ORES_IN_GROUND_STONE;
		}

		return null;
	}

	/**
	 * 获取变体对应的宿主物品标签
	 *
	 * @param type 矿石类型
	 * @return 物品标签
	 */
	@Nullable
	private static TagKey<Item> groundItemTag(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return Tags.Items.ORES_IN_GROUND_DEEPSLATE;
		}

		if (type.is(OreType.NETHER)) {
			return Tags.Items.ORES_IN_GROUND_NETHERRACK;
		}

		if (type.is(OreType.STONE)) {
			return Tags.Items.ORES_IN_GROUND_STONE;
		}

		return null;
	}

	/**
	 * 获取变体使用的模型
	 *
	 * @param provider 方块状态生成器
	 * @param variant  变体配置
	 * @param type     矿石类型
	 * @param path     模型路径
	 * @return 方块模型
	 */
	private static ModelFile model(RegistrateBlockstateProvider provider, Variant variant, OreType type, String path) {
		if (variant.model != null) {
			return provider.models().getExistingFile(variant.model);
		}

		ResourceLocation ore = variant.texture;
		if (ore == null) {
			ore = EtApis.loadResource("block/ore/" + variant.index);
		}

		return provider.models()
				.withExistingParent("block/ore/" + path, provider.modLoc("block/ore/simple_double_layered"))
				.texture("ore", ore)
				.texture("background", background(type));
	}

	/**
	 * 获取变体的背景贴图
	 *
	 * @param type 矿石类型
	 * @return 背景贴图
	 */
	private static ResourceLocation background(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return EtApis.loadVanilla("block/deepslate");
		}

		if (type.is(OreType.NETHER)) {
			return EtApis.loadVanilla("block/netherrack");
		}

		if (type.is(OreType.END)) {
			return EtApis.loadVanilla("block/end_stone");
		}

		return EtApis.loadVanilla("block/stone");
	}

	/**
	 * 获取变体的注册名称
	 *
	 * @param type 矿石类型
	 * @return 方块名称
	 */
	private String blockName(OreType type) {
		String oreName = getName();
		if (type.is(OreType.DEEPSLATE)) {
			return "deepslate_" + oreName + "_ore";
		}

		if (type.is(OreType.NETHER)) {
			return "nether_" + oreName + "_ore";
		}

		if (type.is(OreType.END)) {
			return "end_" + oreName + "_ore";
		}

		return oreName + "_ore";
	}

	/**
	 * 获取变体的英文名称
	 *
	 * @param type 矿石类型
	 * @return 英文名称
	 */
	private String langName(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return "Deepslate " + langName + " Ore";
		}

		if (type.is(OreType.NETHER)) {
			return "Nether " + langName + " Ore";
		}

		if (type.is(OreType.END)) {
			return "End " + langName + " Ore";
		}

		return langName + " Ore";
	}

	/**
	 * 配置变体使用的贴图序号
	 *
	 * @param type  矿石类型
	 * @param index 贴图序号
	 * @return 当前构建器
	 */
	private OreBlockBuilder index(OreType type, int index) {
		Variant variant = variant(type);
		variant.index = index;
		variant.texture = null;
		variant.model = null;
		return this;
	}

	/**
	 * 配置变体使用的独立贴图
	 *
	 * @param type    矿石类型
	 * @param texture 独立贴图
	 * @return 当前构建器
	 */
	private OreBlockBuilder texture(OreType type, ResourceLocation texture) {
		Variant variant = variant(type);
		variant.texture = texture;
		variant.model = null;
		return this;
	}

	/**
	 * 配置变体使用的独立模型
	 *
	 * @param type  矿石类型
	 * @param model 独立模型
	 * @return 当前构建器
	 */
	private OreBlockBuilder model(OreType type, ResourceLocation model) {
		Variant variant = variant(type);
		variant.model = model;
		variant.texture = null;
		return this;
	}

	/**
	 * 获取或创建变体配置
	 *
	 * @param type 矿石类型
	 * @return 变体配置
	 */
	private Variant variant(OreType type) {
		return variants.computeIfAbsent(type, (key) -> {
			return new Variant();
		});
	}

	/**
	 * 矿石变体配置
	 */
	private static class Variant {
		/**
		 * 贴图序号
		 */
		private int index;

		/**
		 * 独立贴图
		 */
		@Nullable
		private ResourceLocation texture;

		/**
		 * 独立模型
		 */
		@Nullable
		private ResourceLocation model;

		private Variant() {
			index = 1;
		}

		/**
		 * 判断变体是否使用独立资源
		 *
		 * @return 是否不参与着色
		 */
		private boolean independent() {
			return texture != null || model != null;
		}
	}
}