package cn.erhio.erhiotech.common.block.drying_rack;

import cn.erhio.erhiotech.api.block.entity.BasicEntityBlock;
import cn.erhio.erhiotech.api.data.context.UseContext;
import cn.erhio.erhiotech.common.recipe.drying.DryingRecipe;
import cn.erhio.erhiotech.common.register.EtBlockEntities;
import cn.erhio.erhiotech.event.StoneAgeEvent;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;

public class DryingRackBlock extends BasicEntityBlock<DryingRackBlockEntity> {
	public static final IntegerProperty LAYERS = BlockStateProperties.LAYERS;
	public static final int MAX_LAYERS = 2;
	private static final VoxelShape SHAPE_SINGLE = box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
	private static final VoxelShape SHAPE_DOUBLE = box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);

	public DryingRackBlock(Properties properties) {
		super(Properties.ofFullCopy(Blocks.OAK_PLANKS)
				.sound(SoundType.BAMBOO)
				.noOcclusion());
		registerDefaultState(defaultBlockState().setValue(LAYERS, 1));
	}

	// 所属的方块实体类型
	@Override
	public BlockEntityType<DryingRackBlockEntity> getBlockEntityType() {
		return EtBlockEntities.DRYING_RACK.get();
	}

	// 所属的方块实体类
	@Override
	public Class<DryingRackBlockEntity> getBlockEntityClass() {
		return DryingRackBlockEntity.class;
	}

	/**
	 * 我知道为什么会有人问这个方块可以含水
	 * <p>
	 * 问就是含水可以当做装饰, 好看
	 *
	 * @return
	 */
	@Override
	protected boolean useWaterlogged() {
		return true;
	}

	// 按层数叠加层数属性
	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(LAYERS);
	}

	// 层数未满时不潜行可叠到上面
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());

		if (state.is(this) && state.getValue(LAYERS) < MAX_LAYERS) {
			return state.setValue(LAYERS, state.getValue(LAYERS) + 1);
		}
		FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
		return defaultBlockState().setValue(LAYERS, 1)
				.setValue(WATERLOGGED, fluid.is(FluidTags.WATER));
	}

	// 手持同类方块且层数未满时允许替换叠放
	@Override
	protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
		if (!context.isSecondaryUseActive() && context.getItemInHand().is(asItem()) && state.getValue(LAYERS) < MAX_LAYERS) {
			return true;
		}
		if (state.getValue(LAYERS) >= MAX_LAYERS) {
			return false;
		}
		return super.canBeReplaced(state, context);
	}

	// 单层八像素高, 双层占满整格
	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(LAYERS) >= MAX_LAYERS ? SHAPE_DOUBLE : SHAPE_SINGLE;
	}

	// 碰撞箱与轮廓一致
	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return getShape(state, level, pos, context);
	}

	// 与玻璃一致, 不压暗周围亮度
	@Override
	protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
		return 1.0F;
	}

	// 天空光可以直接穿过
	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}

	// 视线遮挡按玻璃的空形状处理
	@Override
	protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	// 右键放取晾晒架上的物品
	@Override
	public InteractionResult useOn(UseContext context) {
		DryingRackBlockEntity rack = getBlockEntity(context.getLevel(), context.getPos());
		Player player = context.getPlayer();

		if (rack == null || player == null) {
			return InteractionResult.PASS;
		}
		int taken = takeSlot(rack, player);

		if (taken >= 0) {
			if (context.isClient()) {
				return InteractionResult.SUCCESS;
			}
			StoneAgeEvent.give(player, rack.take(taken));
			return InteractionResult.CONSUME;
		}
		int slot = insertSlot(context, rack);

		if (slot < 0) {
			return InteractionResult.PASS;
		}
		if (context.isClient()) {
			return InteractionResult.SUCCESS;
		}
		ItemStack stack = context.getStack();

		if (!rack.insert(slot, stack)) {
			return InteractionResult.PASS;
		}
		stack.shrink(1);
		player.getInventory().setChanged();
		return InteractionResult.CONSUME;
	}

	// 潜行强取最后一格, 否则只取已完成的一格
	private static int takeSlot(DryingRackBlockEntity rack, Player player) {
		if (player.isShiftKeyDown()) {
			return rack.lastSlot();
		}
		return rack.lastFinished();
	}

	// 先找瞄准层再退另一层的空位
	private static int insertSlot(UseContext context, DryingRackBlockEntity rack) {
		ItemStack stack = context.getStack();

		if (stack.isEmpty() || DryingRecipe.find(context.getLevel(), stack) == null) {
			return -1;
		}
		int layers = rack.slotCount() / DryingRackBlockEntity.LAYER_SLOTS;
		int aimed = 0;

		if (layers > 1 && context.getResult().getLocation().y - context.getPos().getY() >= 0.5) {
			aimed = 1;
		}
		for (int step = 0; step < layers; step++) {
			int base = (aimed + step) % layers * DryingRackBlockEntity.LAYER_SLOTS;
			int slot = rack.emptySlot(base);

			if (slot >= 0) {
				return slot;
			}
		}
		return -1;
	}

	// 方块被替换时掉出内部物品
	@Override
	protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
		if (!state.is(newState.getBlock())) {
			DryingRackBlockEntity rack = getBlockEntity(level, pos);

			if (rack != null) {
				rack.dropItems(level, pos);
			}
		}
		super.onRemove(state, level, pos, newState, movedByPiston);
	}

	// 按层数选择单层或双层模型
	public static <T extends DryingRackBlock> NonNullBiConsumer<DataGenContext<Block, T>, RegistrateBlockstateProvider> genBlockState() {
		return (context, provider) -> {
			ModelFile single = provider.models().getExistingFile(provider.modLoc("block/drying_rack/simple"));
			ModelFile multi = provider.models().getExistingFile(provider.modLoc("block/drying_rack/multi_layer"));
			provider.getVariantBuilder(context.get())
					.forAllStatesExcept((state) -> {
						return ConfiguredModel.builder()
								.modelFile(state.getValue(LAYERS) >= MAX_LAYERS ? multi : single)
								.build();
					}, WATERLOGGED);
		};
	}

	// 双层掉两个, 单层掉一个
	public static <T extends DryingRackBlock> NonNullBiConsumer<RegistrateBlockLootTables, T> genLoot() {
		return (provider, block) -> {
			provider.add(block, LootTable.lootTable()
					.withPool(LootPool.lootPool()
							.setRolls(ConstantValue.exactly(1.0F))
							.add(LootItem.lootTableItem(block)
									.apply(SetItemCountFunction.setCount(ConstantValue.exactly(MAX_LAYERS)))
									.when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
											.setProperties(StatePropertiesPredicate.Builder.properties()
													.hasProperty(LAYERS, MAX_LAYERS))))
							.add(LootItem.lootTableItem(block)
									.when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
											.setProperties(StatePropertiesPredicate.Builder.properties()
													.hasProperty(LAYERS, 1))))
					)
			);
		};
	}
}