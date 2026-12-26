package cn.erhio.erhiotech.api.register.builder.multiblock;

import cn.howxu.mmcr.publicapi.machine.MachineDraft;
import cn.howxu.mmcr.publicapi.structure.StructureDraft;
import cn.howxu.mmcr.registry.ModBlocks;
import lombok.Getter;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * 多方块机器注册项
 */
@Getter
public class MultiblockEntry {
	/**
	 * 已登记机器列表
	 */
	private static final List<MultiblockEntry> ENTRIES = new ArrayList<>();

	/**
	 * 机器 id
	 */
	private final ResourceLocation id;

	/**
	 * 机器定义配置
	 */
	@Nullable
	private final Consumer<MachineDraft> machine;

	/**
	 * 结构配置
	 */
	@Nullable
	private final Consumer<StructureDraft> structure;

	/**
	 * 控制器所在物品栏
	 */
	@Nullable
	private final ResourceKey<CreativeModeTab> tab;

	/**
	 * 创建多方块机器注册项
	 *
	 * @param id        机器 id
	 * @param machine   机器定义配置
	 * @param structure 结构配置
	 * @param tab       控制器所在物品栏
	 */
	public MultiblockEntry(
			ResourceLocation id,
			@Nullable Consumer<MachineDraft> machine,
			@Nullable Consumer<StructureDraft> structure,
			@Nullable ResourceKey<CreativeModeTab> tab
	) {
		this.id = id;
		this.machine = machine;
		this.structure = structure;
		this.tab = tab;
	}

	/**
	 * 获取全部机器
	 *
	 * @return 机器列表
	 */
	public static List<MultiblockEntry> all() {
		return List.copyOf(ENTRIES);
	}

	/**
	 * 登记机器
	 *
	 * @param entry 机器注册项
	 */
	public static void add(MultiblockEntry entry) {
		ENTRIES.add(entry);
	}

	/**
	 * 获取控制器方块
	 *
	 * @return 控制器方块
	 */
	public Block getController() {
		return ModBlocks.controllerFor(id).get();
	}

	public Item getControllerItem() {
		return getController().asItem();
	}

	public ItemStack getControllerStack() {
		return getControllerItem().getDefaultInstance();
	}

	/**
	 * 应用机器定义配置
	 *
	 * @param draft 机器定义草稿
	 */
	public void configureMachine(MachineDraft draft) {
		if (machine != null) {
			machine.accept(draft);
		}
	}

	/**
	 * 应用结构配置
	 *
	 * @param draft 结构草稿
	 */
	public void configureStructure(StructureDraft draft) {
		if (structure != null) {
			structure.accept(draft);
		}
	}
}