package cn.erhio.erhiotech.utils.block;

import lombok.experimental.UtilityClass;
import net.minecraft.tags.BlockTags;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@UtilityClass
public class MiningTypes {
	public final IMiningType NONE = () -> null;

	public final IMiningType PICKAXE = IMiningType.of(BlockTags.MINEABLE_WITH_PICKAXE);
	public final IMiningType AXE = IMiningType.of(BlockTags.MINEABLE_WITH_AXE);
	public final IMiningType SHOVEL = IMiningType.of(BlockTags.MINEABLE_WITH_SHOVEL);
	public final IMiningType HOE = IMiningType.of(BlockTags.MINEABLE_WITH_HOE);

	private final List<IMiningType> VALUES;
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

	public List<IMiningType> values() {
		return VALUES;
	}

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