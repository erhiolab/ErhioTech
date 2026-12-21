package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.common.block.SurfaceResourceBlock;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.SoundType;

import static cn.erhio.erhiotech.common.register.EtRegistrate.REGISTRATE;

/**
 * @author Erhai_lake
 */
public final class EtBlocks {
    /**
     * 地表枯枝
     */
    public static final BlockEntry<SurfaceResourceBlock> TWIG = surfaceResource("twig", Items.STICK, SoundType.WOOD);

    /**
     * 地表燧石
     */
    public static final BlockEntry<SurfaceResourceBlock> ROCK_FLINT = surfaceResource("rock_flint", Items.FLINT, SoundType.STONE);

    /**
     * 地表石块
     */
    public static final BlockEntry<SurfaceResourceBlock> LOOSE_STONE = surfaceResource("loose_stone", () -> EtItems.COBBLESTONE_PIECE.get(), SoundType.STONE);

    /**
     * 注册可拾取的地表资源, 不创建对应的方块物品
     * @param path 方块路径
     * @param resource 拾取物品
     * @param sound 方块音效
     * @return 地表资源注册项
     */
    private static BlockEntry<SurfaceResourceBlock> surfaceResource(String path, ItemLike resource, SoundType sound) {
        return REGISTRATE.block(path, properties -> new SurfaceResourceBlock(properties, resource))
                .properties(properties -> properties.noCollission().instabreak().sound(sound))
                .register();
    }

    /**
     * 触发类初始化, 提交静态方块注册项
     */
    static void register() {
    }

    /**
     * 私有构造函数
     */
    private EtBlocks() {
    }
}
