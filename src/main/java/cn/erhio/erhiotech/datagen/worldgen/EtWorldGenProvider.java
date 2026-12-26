package cn.erhio.erhiotech.datagen.worldgen;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.datagen.worldgen.type.EtBiomeModifiers;
import cn.erhio.erhiotech.datagen.worldgen.type.EtConfiguredFeatures;
import cn.erhio.erhiotech.datagen.worldgen.type.EtPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * 世界生成数据提供器
 */
public class EtWorldGenProvider extends DatapackBuiltinEntriesProvider {
	/**
	 * 配置地物, 放置地物和群系修改器的注册入口
	 */
	private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
			.add(Registries.CONFIGURED_FEATURE, EtConfiguredFeatures::bootstrap)
			.add(Registries.PLACED_FEATURE, EtPlacedFeatures::bootstrap)
			.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, EtBiomeModifiers::bootstrap);

	/**
	 * 初始化世界生成数据提供器
	 *
	 * @param output 数据包输出位置
	 * @param future 注册表查询的异步结果
	 */
	public EtWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future, BUILDER, Set.of(ErhioTech.MODID));
	}
}