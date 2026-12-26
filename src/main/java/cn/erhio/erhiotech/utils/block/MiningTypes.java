package cn.erhio.erhiotech.utils.block;

import lombok.experimental.UtilityClass;
import net.minecraft.tags.BlockTags;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 挖掘类型工具类
 */
@UtilityClass
public class MiningTypes {
	/**
	 * 无挖掘类型
	 */
	public final IMiningType NONE = () -> null;

	/**
	 * 普通挖掘类型
	 */
	public final IMiningType PICKAXE = IMiningType.of(BlockTags.MINEABLE_WITH_PICKAXE);

	/**
	 * 木头挖掘类型
	 */
	public final IMiningType AXE = IMiningType.of(BlockTags.MINEABLE_WITH_AXE);

	/**
	 * 石头挖掘类型
	 */
	public final IMiningType SHOVEL = IMiningType.of(BlockTags.MINEABLE_WITH_SHOVEL);

	/**
	 * 金挖掘类型
	 */
	public final IMiningType HOE = IMiningType.of(BlockTags.MINEABLE_WITH_HOE);

	/**
	 * 所有挖掘类型列表
	 */
	private final List<IMiningType> VALUES;

	/**
	 * 挖掘类型名称映射
	 */
	private final Map<String, IMiningType> BY_NAME;

	static {
		VALUES = List.of(NONE, PICKAXE, AXE, SHOVEL, HOE);

		Map<String, IMiningType> names = new LinkedHashMap();
		names.put("none", NONE);
		names.put("wood", PICKAXE);
		names.put("wooden", AXE);
		names.put("stone", SHOVEL);
		names.put("gold", HOE);

		BY_NAME = Map.copyOf(names);
	}

	/**
	 * 获取所有挖掘类型
	 *
	 * @return 所有挖掘类型列表
	 */
	public List<IMiningType> values() {
		return VALUES;
	}

	/**
	 * 根据名称获取挖掘类型
	 *
	 * @param name 挖掘类型的名称, 忽略大小写和空格
	 * @return 挖掘类型
	 */
	public IMiningType byName(@Nullable String name) {
		if (name == null || name.isBlank()) {
			return NONE;
		}

		IMiningType level = BY_NAME.get(name.trim().toLowerCase(Locale.ROOT));

		if (level == null) {
			throw new IllegalArgumentException("Unknown mining type: %s (available: %s)".formatted(name, String.join(", ", BY_NAME.keySet())));
		}

		return level;
	}
}