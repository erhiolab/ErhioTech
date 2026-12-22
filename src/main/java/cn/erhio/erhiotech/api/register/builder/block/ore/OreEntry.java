package cn.erhio.erhiotech.api.register.builder.block.ore;

import cn.erhio.erhiotech.common.block.ore.OreBlock;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;

/**
 * 矿石方块注册项
 */
@Getter
public class OreEntry extends BlockEntry<OreBlock> {
	/**
	 * 石头变体
	 */
	@Nullable
	private final BlockEntry<OreBlock> stone;

	/**
	 * 深板岩变体
	 */
	@Nullable
	private final BlockEntry<OreBlock> deepslate;

	/**
	 * 下界变体
	 */
	@Nullable
	private final BlockEntry<OreBlock> nether;

	/**
	 * 末地变体
	 */
	@Nullable
	private final BlockEntry<OreBlock> end;

	/**
	 * 创建矿石注册项
	 *
	 * @param owner     所属注册表
	 * @param primary   主变体
	 * @param stone     石头变体
	 * @param deepslate 深板岩变体
	 * @param nether    下界变体
	 * @param end       末地变体
	 */
	public OreEntry(AbstractRegistrate<?> owner, BlockEntry<OreBlock> primary, @Nullable BlockEntry<OreBlock> stone, @Nullable BlockEntry<OreBlock> deepslate, @Nullable BlockEntry<OreBlock> nether, @Nullable BlockEntry<OreBlock> end) {
		super(owner, primary);
		this.stone = stone;
		this.deepslate = deepslate;
		this.nether = nether;
		this.end = end;
	}
}