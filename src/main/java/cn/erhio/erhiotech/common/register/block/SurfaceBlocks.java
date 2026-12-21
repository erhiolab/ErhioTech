package cn.erhio.erhiotech.common.register.block;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.common.block.SurfaceResourceBlock;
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
	public static final BlockEntry<SurfaceResourceBlock> TWIG;

	/**
	 * 地表燧石
	 */
	public static final BlockEntry<SurfaceResourceBlock> ROCK_FLINT;

	/**
	 * 地表石块
	 */
	public static final BlockEntry<SurfaceResourceBlock> LOOSE_STONE;

	static {
		TWIG = surfaceResource("twig", Items.STICK, SoundType.WOOD)
				.blockstate(SurfaceResourceBlock.genBlockState("twig"))
				.loot(SurfaceResourceBlock.genLoot())
				.lang("Dry Twig")
				.register();
		ROCK_FLINT = surfaceResource("rock_flint", Items.FLINT, SoundType.STONE)
				.blockstate(SurfaceResourceBlock.genBlockState("rock_flint"))
				.loot(SurfaceResourceBlock.genLoot())
				.lang("Loose Flint")
				.register();
		LOOSE_STONE = surfaceResource("loose_stone", EtItems.COBBLESTONE_PIECE, SoundType.STONE)
				.blockstate(SurfaceResourceBlock.genBlockState("loose_stone"))
				.loot(SurfaceResourceBlock.genLoot())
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
	private static BlockBuilder<SurfaceResourceBlock, ?> surfaceResource(String path, ItemLike resource, SoundType sound) {
		return EtApis.REGISTRATE.block(path, (properties) -> {
					return new SurfaceResourceBlock(properties, resource);
				})
				.properties((properties) -> {
					return properties.noCollission().instabreak().sound(sound);
				});
	}

	public static void init() {
	}
}