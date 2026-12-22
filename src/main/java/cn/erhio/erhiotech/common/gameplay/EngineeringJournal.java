package cn.erhio.erhiotech.common.gameplay;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * @author Erhai_lake
 */
@EventBusSubscriber(modid = ErhioTech.MODID)
@Getter
@RequiredArgsConstructor
public class EngineeringJournal implements CustomPacketPayload {
	/**
	 * 已记录的工程节点
	 */
	private final int entries;

	/**
	 * 手记同步包
	 */
	private static final Type<EngineeringJournal> TYPE = new Type<>(EtApis.loadResource("journal"));

	/**
	 * 本地玩家的手记副本
	 */
	private static final String CACHE = EtApis.loadResource("journal_entries").toString();

	/**
	 * 各阶段的独立记录, 位值只用于网络同步
	 *
	 * @author Erhai_lake
	 */
	public enum Entry {
		/**
		 * 编绳
		 */
		ROPE("rope", 1),
		/**
		 * 打制石片
		 */
		FLAKE("flake", 2),
		/**
		 * 制作小刀
		 */
		KNIFE("knife", 4),
		/**
		 * 制作斧头
		 */
		AXE("axe", 8),
		/**
		 * 制作工作台
		 */
		BENCH("bench", 16),
		/**
		 * 制作营火
		 */
		CAMP("camp", 32),
		/**
		 * 首次点燃营火
		 */
		FIRE("first_fire", 64),
		STONE("stone", 128),
		KNAPPING("knapping", 256),
		HAMMER("hammer", 512);

		/**
		 * 章节标识
		 */
		public final String id;

		/**
		 * 同步位
		 */
		private final int bit;

		/**
		 * 定义手记节点
		 *
		 * @param id  章节标识
		 * @param bit 同步位
		 */
		Entry(String id, int bit) {
			this.id = id;
			this.bit = bit;
		}
	}

	/**
	 * 获取数据包类型
	 *
	 * @return 手记同步包类型
	 */
	@Override
	public Type<EngineeringJournal> type() {
		return TYPE;
	}

	/**
	 * 注册单向同步, 客户端只保留本地玩家的阅读副本
	 *
	 * @param event 网络注册事件
	 */
	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		event.registrar("1")
				.playToClient(
						TYPE,
						StreamCodec.composite(ByteBufCodecs.VAR_INT, EngineeringJournal::getEntries, EngineeringJournal::new),
						(packet, context) -> {
							context.player().getPersistentData().putInt(CACHE, packet.entries);
						});
	}

	/**
	 * 获取本地手记
	 *
	 * @param player 本地玩家
	 * @return 已同步的节点
	 */
	public static EngineeringJournal read(Player player) {
		return new EngineeringJournal(player.getPersistentData().getInt(CACHE));
	}

	/**
	 * 判断指定经历是否已经发生
	 *
	 * @param entry 节点
	 * @return 是否已记录
	 */
	public boolean has(Entry entry) {
		return (entries & entry.bit) != 0;
	}

	/**
	 * 首次完成节点时写入玩家存档并推送提示
	 *
	 * @param player 玩家
	 * @param entry  手记节点
	 */
	public static void record(Player player, Entry entry) {
		if (!(player instanceof ServerPlayer serverPlayer)) {
			return;
		}
		CompoundTag data = progress(player);
		String key = EtApis.loadResource(entry.id).toString();
		if (!data.getBoolean(key)) {
			data.putBoolean(key, true);
			sync(serverPlayer);
			player.displayClientMessage(
					Component.translatable(
							EtTranKeys.JOURNAL_UPDATED,
							Component.translatable(EtTranKeys.journalKey(entry.id, "title")),
							Component.keybind(EtTranKeys.KEY_JOURNAL)
					),
					true
			);
		}
	}

	// 批量更新手记节点, 仅同步一次
	public static void setAllUnlocked(ServerPlayer player, boolean unlocked) {
		CompoundTag data = progress(player);
		for (Entry entry : Entry.values()) {
			String key = EtApis.loadResource(entry.id).toString();
			if (unlocked) {
				data.putBoolean(key, true);
			} else {
				data.remove(key);
			}
		}
		sync(player);
	}

	/**
	 * 将持久化节点打包发送给对应玩家
	 *
	 * @param player 服务端玩家
	 */
	public static void sync(ServerPlayer player) {
		CompoundTag data = progress(player);
		int flags = 0;
		for (Entry entry : Entry.values()) {
			if (data.getBoolean(EtApis.loadResource(entry.id).toString())) {
				flags |= entry.bit;
			}
		}
		PacketDistributor.sendToPlayer(player, new EngineeringJournal(flags));
	}

	/**
	 * 获取死亡后保留的玩家进度
	 *
	 * @param player 玩家
	 * @return 进度数据
	 */
	public static CompoundTag progress(Player player) {
		CompoundTag root = player.getPersistentData();
		if (!root.contains(Player.PERSISTED_NBT_TAG)) {
			root.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
		}
		return root.getCompound(Player.PERSISTED_NBT_TAG);
	}
}