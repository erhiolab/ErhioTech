package cn.erhio.erhiotech.api.register.builder.block.architecture;

import cn.erhio.erhiotech.api.block.architecture.ArchitectureBlock;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import lombok.Getter;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import org.jetbrains.annotations.Nullable;

/**
 * 建筑方块注册项
 */
@Getter
public class ArchitectureEntry<T extends ArchitectureBlock> extends BlockEntry<T> {
	/**
	 * 台阶变体
	 */
	@Nullable
	private final BlockEntry<SlabBlock> slab;

	/**
	 * 楼梯变体
	 */
	@Nullable
	private final BlockEntry<StairBlock> stairs;

	/**
	 * 墙变体
	 */
	@Nullable
	private final BlockEntry<WallBlock> wall;

	/**
	 * 创建建筑方块注册项
	 *
	 * @param owner  所属注册表
	 * @param full   完整方块
	 * @param slab   台阶变体
	 * @param stairs 楼梯变体
	 * @param wall   墙变体
	 */
	public ArchitectureEntry(AbstractRegistrate<?> owner, BlockEntry<T> full, @Nullable BlockEntry<SlabBlock> slab, @Nullable BlockEntry<StairBlock> stairs, @Nullable BlockEntry<WallBlock> wall) {
		super(owner, full);
		this.slab = slab;
		this.stairs = stairs;
		this.wall = wall;
	}

	/**
	 * 获取完整方块
	 *
	 * @return 完整方块注册项
	 */
	public BlockEntry<T> getFull() {
		return this;
	}
}