package cn.erhio.erhiotech.api.register.builder.port;

import cn.erhio.erhiotech.api.EtApis;
import cn.howxu.mmcr.internal.port.IOPortKind;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

/**
 * 端口注册项
 */
@Getter
public class PortEntry {
	/**
	 * 已登记端口列表
	 */
	private static final List<PortEntry> ENTRIES = new ArrayList<>();

	/**
	 * 端口类型
	 */
	private final IOPortKind kind;

	/**
	 * 创建端口注册项
	 *
	 * @param kind 端口类型
	 */
	public PortEntry(IOPortKind kind) {
		this.kind = kind;
	}

	/**
	 * 获取全部端口
	 *
	 * @return 端口列表
	 */
	public static List<PortEntry> all() {
		return List.copyOf(ENTRIES);
	}

	/**
	 * 登记端口
	 *
	 * @param entry 端口注册项
	 */
	public static void add(PortEntry entry) {
		ENTRIES.add(entry);
	}

	/**
	 * 获取端口 id
	 *
	 * @return 端口 id
	 */
	public String getId() {
		return kind.id();
	}

	/**
	 * 获取端口方块 id
	 *
	 * @return 端口方块 id
	 */
	public ResourceLocation getBlockId() {
		return EtApis.loadMMCR(kind.id());
	}

	/**
	 * 获取端口方块
	 *
	 * @return 端口方块
	 */
	public Block getBlock() {
		return BuiltInRegistries.BLOCK.get(getBlockId());
	}
}