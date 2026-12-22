package cn.erhio.erhiotech.common.block;

import cn.erhio.erhiotech.api.block.BasicBlock;
import cn.erhio.erhiotech.common.gameplay.EngineeringJournal;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;

/**
 * @author Erhai_lake
 */
public class SurfaceBlock extends BasicBlock {
	/**
	 * 拾取物品
	 */
	@Getter
	private final ItemLike resource;

	/**
	 * 创建地表资源
	 *
	 * @param properties 方块属性
	 * @param resource   拾取物品
	 */
	public SurfaceBlock(Properties properties, ItemLike resource) {
		super(properties);
		this.resource = resource;
	}

	/**
	 * 为选取方块和信息提示提供对应物品
	 *
	 * @param state  方块状态
	 * @param target 命中结果
	 * @param level  世界
	 * @param pos    方块坐标
	 * @param player 选取方块的玩家
	 * @return 对应资源
	 */
	@Override
	public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
		return new ItemStack(resource);
	}

	/**
	 * 获取选取范围
	 *
	 * @param state   方块状态
	 * @param level   世界
	 * @param pos     方块坐标
	 * @param context 碰撞上下文
	 * @return 地表资源形状
	 */
	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return box(2, 0, 2, 14, 3, 14);
	}

	/**
	 * 检查地面支撑
	 *
	 * @param state 方块状态
	 * @param level 世界
	 * @param pos   方块坐标
	 * @return 下方是否有坚固表面
	 */
	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return level.getBlockState(pos.below())
				.isFaceSturdy(level, pos.below(), Direction.UP);
	}

	/**
	 * 地面消失时移除资源
	 *
	 * @param state       方块状态
	 * @param direction   更新方向
	 * @param neighbor    相邻方块
	 * @param level       世界
	 * @param pos         方块坐标
	 * @param neighborPos 相邻坐标
	 * @return 更新后的状态
	 */
	@Override
	public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
		return direction == Direction.DOWN
				&& !canSurvive(state, level, pos)
				? Blocks.AIR.defaultBlockState()
				: state;
	}

	/**
	 * 右键拾取资源
	 *
	 * @param state  方块状态
	 * @param level  世界
	 * @param pos    方块坐标
	 * @param player 玩家
	 * @param hit    命中位置
	 * @return 拾取结果
	 */
	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!level.isClientSide && level.removeBlock(pos, false)) {
			ItemStack stack = new ItemStack(resource);
			if (stack.is(EtItemTags.STONE_PIECES)) {
				EngineeringJournal.record(player, EngineeringJournal.Entry.STONE);
			}
			if (!player.addItem(stack)) {
				player.drop(stack, false);
			}
		}
		return InteractionResult.sidedSuccess(level.isClientSide);
	}

	/**
	 * 生成地表资源的方块状态
	 *
	 * @param block 模型名称
	 * @return 方块状态生成器
	 */
	public static <T extends Block> NonNullBiConsumer<DataGenContext<Block, T>, RegistrateBlockstateProvider> genBlockState(String block) {
		return (context, provider) -> {
			ModelFile model = provider.models().getExistingFile(provider.modLoc("block/" + block));
			provider.getVariantBuilder(context.get())
					.forAllStates((state) -> {
						return ConfiguredModel.allYRotations(model, 0, false);
					});
		};
	}

	/**
	 * 生成地表资源的掉落表
	 *
	 * @return 掉落表生成器
	 */
	public static <T extends SurfaceBlock> NonNullBiConsumer<RegistrateBlockLootTables, T> genLoot() {
		return (provider, block) -> {
			SurfaceBlock surfaceBlock = block;
			provider.add(surfaceBlock, provider.createSingleItemTable(surfaceBlock.resource));
		};
	}
}