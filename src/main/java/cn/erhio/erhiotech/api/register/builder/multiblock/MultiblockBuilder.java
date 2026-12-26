package cn.erhio.erhiotech.api.register.builder.multiblock;

import cn.erhio.erhiotech.api.EtApis;
import cn.howxu.mmcr.publicapi.machine.MachineDraft;
import cn.howxu.mmcr.publicapi.structure.StructureDraft;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

/**
 * 多方块机器构建器
 */
public class MultiblockBuilder {
	/**
	 * 机器 id
	 */
	private final ResourceLocation id;

	/**
	 * 机器定义配置
	 */
	@Nullable
	private Consumer<MachineDraft> machine;

	/**
	 * 结构配置
	 */
	@Nullable
	private Consumer<StructureDraft> structure;

	/**
	 * 控制器所在物品栏
	 */
	@Nullable
	private ResourceKey<CreativeModeTab> tab;

	/**
	 * 创建多方块机器构建器
	 *
	 * @param name 机器名称
	 */
	public MultiblockBuilder(String name) {
		id = EtApis.loadResource(name);
	}

	/**
	 * 设置机器定义配置
	 *
	 * @param machine 机器定义配置
	 * @return 当前构建器
	 */
	public MultiblockBuilder machine(Consumer<MachineDraft> machine) {
		this.machine = machine;
		return this;
	}

	/**
	 * 设置结构配置
	 *
	 * @param structure 结构配置
	 * @return 当前构建器
	 */
	public MultiblockBuilder structure(Consumer<StructureDraft> structure) {
		this.structure = structure;
		return this;
	}

	/**
	 * 不把控制器加入任何物品栏
	 *
	 * @return 当前构建器
	 */
	public MultiblockBuilder tab() {
		return this;
	}

	/**
	 * 设置控制器所在物品栏
	 *
	 * @param tab 物品栏
	 * @return 当前构建器
	 */
	public MultiblockBuilder tab(ResourceKey<CreativeModeTab> tab) {
		this.tab = tab;
		return this;
	}

	/**
	 * 完成注册
	 *
	 * @return 机器注册项
	 */
	public MultiblockEntry register() {
		MultiblockEntry entry = new MultiblockEntry(id, machine, structure, tab);
		MultiblockEntry.add(entry);
		return entry;
	}
}