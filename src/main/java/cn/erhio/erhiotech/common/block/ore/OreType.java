package cn.erhio.erhiotech.common.block.ore;

public enum OreType {
	STONE,
	DEEPSLATE,
	NETHER,
	END;

	public boolean is(OreType type) {
		return equals(type);
	}
}