package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.block.SurfaceResourceBlock;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * @author Erhai_lake
 */
public final class EtBlocks {
    /**
     * 块注册器
     */
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Erhiotech.MODID);

    /**
     * 地表枯枝
     */
    public static final DeferredBlock<SurfaceResourceBlock> TWIG = BLOCKS.register("twig",
            () -> new SurfaceResourceBlock(Items.STICK, SoundType.WOOD)
    );

    /**
     * 地表燧石
     */
    public static final DeferredBlock<SurfaceResourceBlock> ROCK_FLINT = BLOCKS.register("rock_flint",
            () -> new SurfaceResourceBlock(Items.FLINT, SoundType.STONE)
    );

    /**
     * 私有构造函数
     */
    private EtBlocks() {
    }
}
