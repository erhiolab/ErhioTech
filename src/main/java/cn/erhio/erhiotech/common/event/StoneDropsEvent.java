package cn.erhio.erhiotech.common.event;

import cn.erhio.erhiotech.common.register.EtItems;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.Map;

/**
 * @author Erhai_lake
 */
public final class StoneDropsEvent {
    /**
     * 每个整块对应的碎块数量
     */
    private static final int PIECES_PER_BLOCK = 2;

    /**
     * 可拆分的普通掉落物及其对应碎块
     */
    private static final Map<Block, ItemEntry<Item>> PIECES = Map.of(
            Blocks.COBBLESTONE, EtItems.COBBLESTONE_PIECE,
            Blocks.ANDESITE, EtItems.ANDESITE_PIECE,
            Blocks.BASALT, EtItems.BASALT_PIECE,
            Blocks.DIORITE, EtItems.DIORITE_PIECE,
            Blocks.GRANITE, EtItems.GRANITE_PIECE,
            Blocks.COBBLED_DEEPSLATE, EtItems.DEEPSLATE_PIECE
    );

    /**
     * 私有构造函数
     */
    private StoneDropsEvent() {
    }

    /**
     * 将燧石镐采集的普通岩石掉落替换为同种碎块
     * @param event 方块掉落事件
     */
    public static void onBlockDrops(BlockDropsEvent event) {
        if (!EtItems.FLINT_PICKAXE.isIn(event.getTool()) || !(event.getBreaker() instanceof Player player)
                || player.isCreative() || player.isSpectator()) {
            return;
        }

        var level = event.getLevel();
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) || level.restoringBlockSnapshots) {
            return;
        }

        Block material = event.getState().getBlock();
        // 只替换普通掉落, 保留精准采集得到的石头和深板岩.
        if (material == Blocks.STONE) {
            material = Blocks.COBBLESTONE;
        } else if (material == Blocks.DEEPSLATE) {
            material = Blocks.COBBLED_DEEPSLATE;
        }

        ItemEntry<Item> piece = PIECES.get(material);
        if (piece == null) {
            return;
        }

        for (var drop : event.getDrops()) {
            var stack = drop.getItem();
            if (stack.is(material.asItem())) {
                drop.setItem(piece.asStack(stack.getCount() * PIECES_PER_BLOCK));
            }
        }
    }
}
