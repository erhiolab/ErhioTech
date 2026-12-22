package cn.erhio.erhiotech.common.block.ore;

import cn.erhio.erhiotech.api.block.BasicBlock;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class OreBlock extends BasicBlock {
	@Getter
	public final OreType type;

	public OreBlock(Properties properties, OreType type) {
		super(properties);
		this.type = type;
	}

	@Override
	public SoundType getSoundType(BlockState state, LevelReader level, BlockPos pos, @Nullable Entity entity) {
		return getSound(type);
	}

	@Override
	public float defaultDestroyTime() {
		return getDestroyTime(type);
	}

	/**
	 * 获取矿石类型的音效
	 *
	 * @param type 矿石类型
	 * @return 方块音效
	 */
	public static SoundType getSound(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return SoundType.DEEPSLATE;
		}

		if (type.is(OreType.NETHER)) {
			return SoundType.NETHER_ORE;
		}

		return SoundType.STONE;
	}

	/**
	 * 获取矿石类型的硬度
	 *
	 * @param type 矿石类型
	 * @return 挖掘时间
	 */
	public static float getDestroyTime(OreType type) {
		if (type.is(OreType.DEEPSLATE)) {
			return 6.5F;
		}

		return 5.0F;
	}
}