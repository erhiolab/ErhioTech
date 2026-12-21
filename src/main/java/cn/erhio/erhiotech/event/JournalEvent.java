package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.gameplay.EngineeringJournal;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class JournalEvent {
	/**
	 * 新版手记的开场提示标记
	 */
	private static final String INTRO = "erhiotech:journal_intro";

	/**
	 * 同步进度并在首次进入时提供开场线索
	 * @param event 玩家登录事件
	 */
	@SubscribeEvent
	public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			EngineeringJournal.sync(player);
			CompoundTag data = EngineeringJournal.progress(player);
			if (!data.getBoolean(INTRO)) {
				data.putBoolean(INTRO, true);
				player.sendSystemMessage(Component.translatable(EtTranKeys.JOURNAL_SIGNAL).withStyle(ChatFormatting.GOLD));
				player.sendSystemMessage(Component.translatable(EtTranKeys.JOURNAL_HINT, Component.keybind(EtTranKeys.KEY_JOURNAL)));
			}
		}
	}

	/**
	 * 重生后恢复阅读副本
	 * @param event 重生事件
	 */
	@SubscribeEvent
	public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			EngineeringJournal.sync(player);
		}
	}

	/**
	 * 切换维度后恢复阅读副本
	 * @param event 维度切换事件
	 */
	@SubscribeEvent
	public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			EngineeringJournal.sync(player);
		}
	}

	/**
	 * 记录玩家实际完成的制作, 允许跳过任意前置节点
	 * @param event 合成事件
	 */
	@SubscribeEvent
	public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer player)) {
			return;
		}
		ItemStack result = event.getCrafting();
		if (EtItems.GRASS_ROPE.isIn(result)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.ROPE);
		} else if (EtTools.FLINT_KNIFE.isIn(result)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.KNIFE);
		} else if (EtTools.FLINT_AXE.isIn(result)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.AXE);
		} else if (result.is(Items.CRAFTING_TABLE)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.BENCH);
		} else if (result.is(Items.CAMPFIRE)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.CAMP);
		}
	}
}