package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.item.BasicItem;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.List;
import java.util.Map;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class StoneDropsEvent {
	/**
	 * 每个整块对应的碎块数量
	 */
	private static final int PIECES_PER_BLOCK = 2;

	/**
	 * 可拆分的普通掉落物及其对应碎块
	 */
	private static final Map<Block, ItemEntry<BasicItem>> PIECES = Map.of(
			Blocks.COBBLESTONE, EtItems.COBBLESTONE_PIECE,
			Blocks.ANDESITE, EtItems.ANDESITE_PIECE,
			Blocks.BASALT, EtItems.BASALT_PIECE,
			Blocks.DIORITE, EtItems.DIORITE_PIECE,
			Blocks.GRANITE, EtItems.GRANITE_PIECE,
			Blocks.COBBLED_DEEPSLATE, EtItems.DEEPSLATE_PIECE
	);

	/**
	 * 将燧石镐采集的普通岩石掉落替换为同种碎块
	 *
	 * @param event 方块掉落事件
	 */
	@SubscribeEvent
	public static void onBlockDrops(BlockDropsEvent event) {
		if (!EtTools.FLINT_PICKAXE.isIn(event.getTool()) || !(event.getBreaker() instanceof Player player)
				|| player.isCreative() || player.isSpectator()) {
			return;
		}

		ServerLevel level = event.getLevel();
		if (!level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) || level.restoringBlockSnapshots) {
			return;
		}

		// 只替换普通掉落, 保留精准采集得到的石头和深板岩.
		Block material = event.getState().getBlock();
		if (material == Blocks.STONE) {
			material = Blocks.COBBLESTONE;
		} else if (material == Blocks.DEEPSLATE) {
			material = Blocks.COBBLED_DEEPSLATE;
		}

		ItemEntry<BasicItem> piece = PIECES.get(material);
		if (piece == null) {
			return;
		}

		List<ItemEntity> drops = event.getDrops();
		for (ItemEntity drop : drops) {
			ItemStack stack = drop.getItem();
			if (stack.is(material.asItem())) {
				drop.setItem(piece.asStack(stack.getCount() * PIECES_PER_BLOCK));
			}
		}
	}
}