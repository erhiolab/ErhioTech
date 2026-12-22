package cn.erhio.erhiotech.event;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.gameplay.EngineeringJournal;
import cn.erhio.erhiotech.common.register.EtItems;
import cn.erhio.erhiotech.common.register.item.EtTools;
import cn.erhio.erhiotech.tags.EtItemTags;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.Collection;
import java.util.List;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
public class JournalEvent {
	/**
	 * 新版手记的开场提示标记
	 */
	private static final String INTRO = "erhiotech:journal_intro";

	// 服务端只注册进度管理子命令, 打开手记由客户端处理
	@SubscribeEvent
	public static void onCommands(RegisterCommandsEvent event) {
		event.getDispatcher().register(Commands.literal(ErhioTech.MODID)
				.then(Commands.literal("journal")
						.requires((source) -> {
							return source.hasPermission(Commands.LEVEL_GAMEMASTERS);
						})
						.then(progressCommand("reset", false))
						.then(progressCommand("unlockall", true))
				)
		);
	}

	// 支持原版玩家选择器, 省略目标时操作执行者
	private static LiteralArgumentBuilder<CommandSourceStack> progressCommand(String name, boolean unlocked) {
		return Commands.literal(name)
				.executes((context) -> {
					CommandSourceStack source = context.getSource();
					return updateProgress(source, List.of(source.getPlayerOrException()), unlocked);
				})
				.then(Commands.argument("targets", EntityArgument.players())
						.executes((context) -> {
							return updateProgress(context.getSource(), EntityArgument.getPlayers(context, "targets"), unlocked);
						})
				);
	}

	// 分别同步目标玩家的手记, 汇总反馈给执行者
	private static int updateProgress(CommandSourceStack source, Collection<ServerPlayer> targets, boolean unlocked) {
		for (ServerPlayer player : targets) {
			EngineeringJournal.setAllUnlocked(player, unlocked);
		}
		source.sendSuccess(() -> {
			return Component.translatable(unlocked ? EtTranKeys.JOURNAL_UNLOCKED_ALL : EtTranKeys.JOURNAL_RESET, targets.size());
		}, true);
		return targets.size();
	}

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

	// 采石和打破地表石块后, 拾取掉落物时记录
	@SubscribeEvent
	public static void onPickup(ItemEntityPickupEvent.Post event) {
		if (event.getOriginalStack().is(EtItemTags.STONE_PIECES)) {
			EngineeringJournal.record(event.getPlayer(), EngineeringJournal.Entry.STONE);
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
		if (EtTools.STONE_HAMMER.isIn(result)) {
			EngineeringJournal.record(player, EngineeringJournal.Entry.HAMMER);
		} else if (EtItems.GRASS_ROPE.isIn(result)) {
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