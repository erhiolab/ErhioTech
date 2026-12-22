package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.block.SurfaceBlock;
import cn.erhio.erhiotech.common.register.EtItems;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.SoundType;

public class SurfaceBlocks {
	/**
	 * 地表枯枝
	 */
	public static final BlockEntry<SurfaceBlock> TWIG;

	/**
	 * 地表燧石
	 */
	public static final BlockEntry<SurfaceBlock> ROCK_FLINT;

	/**
	 * 地表石块
	 */
	public static final BlockEntry<SurfaceBlock> LOOSE_STONE;

	static {
		TWIG = surfaceResource("twig", Items.STICK, SoundType.WOOD)
				.blockstate(SurfaceBlock.genBlockState("twig"))
				.loot(SurfaceBlock.genLoot())
				.lang("Dry Twig")
				.register();
		ROCK_FLINT = surfaceResource("rock_flint", Items.FLINT, SoundType.STONE)
				.blockstate(SurfaceBlock.genBlockState("rock_flint"))
				.loot(SurfaceBlock.genLoot())
				.lang("Loose Flint")
				.register();
		LOOSE_STONE = surfaceResource("loose_stone", EtItems.COBBLESTONE_PIECE, SoundType.STONE)
				.blockstate(SurfaceBlock.genBlockState("loose_stone"))
				.loot(SurfaceBlock.genLoot())
				.lang("Loose Stone")
				.register();
	}

	/**
	 * 注册可拾取的地表资源, 不创建对应的方块物品
	 *
	 * @param path     方块路径
	 * @param resource 拾取物品
	 * @param sound    方块音效
	 * @return 地表资源注册项
	 */
	private static BlockBuilder<SurfaceBlock, ?> surfaceResource(String path, ItemLike resource, SoundType sound) {
		return EtApis.REGISTRATE.block(path, (properties) -> {
					return new SurfaceBlock(properties, resource);
				})
				.properties((properties) -> {
					return properties.noCollission()
							.instabreak()
							.sound(sound);
				});
	}

	public static void init() {
	}
}