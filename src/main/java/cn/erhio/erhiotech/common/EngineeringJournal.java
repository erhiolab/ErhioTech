package cn.erhio.erhiotech.common;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.register.EtItems;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * @param entries 已记录的工程节点
 * @author Erhai_lake
 */
public record EngineeringJournal(int entries) implements CustomPacketPayload {
    /**
     * 手记同步包
     */
    private static final Type<EngineeringJournal> TYPE = new Type<>(Erhiotech.id("journal"));

    /**
     * 本地玩家的手记副本
     */
    private static final String CACHE = "erhiotech:journal_entries";

    /**
     * 新版手记的开场提示标记
     */
    private static final String INTRO = "erhiotech:journal_intro";

    /**
     * 第零阶段的独立记录, 位值只用于网络同步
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
        FIRE("first_fire", 64);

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
         * @param id 章节标识
         * @param bit 同步位
         */
        Entry(String id, int bit) {
            this.id = id;
            this.bit = bit;
        }
    }

    /**
     * 获取数据包类型
     * @return 手记同步包类型
     */
    @Override
    public Type<EngineeringJournal> type() {
        return TYPE;
    }

    /**
     * 注册单向同步, 客户端只保留本地玩家的阅读副本
     * @param event 网络注册事件
     */
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(TYPE,
                StreamCodec.composite(ByteBufCodecs.VAR_INT, EngineeringJournal::entries, EngineeringJournal::new),
                (packet, context) -> context.player().getPersistentData().putInt(CACHE, packet.entries())
        );
    }

    /**
     * 获取本地手记
     * @param player 本地玩家
     * @return 已同步的节点
     */
    public static EngineeringJournal read(Player player) {
        return new EngineeringJournal(player.getPersistentData().getInt(CACHE));
    }

    /**
     * 判断指定经历是否已经发生
     * @param entry 节点
     * @return 是否已记录
     */
    public boolean has(Entry entry) {
        return (entries & entry.bit) != 0;
    }

    /**
     * 同步进度并在首次进入时提供开场线索
     * @param event 玩家登录事件
     */
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            sync(player);
            CompoundTag data = progress(player);
            if (!data.getBoolean(INTRO)) {
                data.putBoolean(INTRO, true);
                player.sendSystemMessage(Component.translatable("journal.erhiotech.signal").withStyle(ChatFormatting.GOLD));
                player.sendSystemMessage(Component.translatable("journal.erhiotech.hint", Component.keybind("key.erhiotech.journal")));
            }
        }
    }

    /**
     * 重生后恢复阅读副本
     * @param event 重生事件
     */
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            sync(player);
        }
    }

    /**
     * 切换维度后恢复阅读副本
     * @param event 维度切换事件
     */
    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            sync(player);
        }
    }

    /**
     * 记录玩家实际完成的制作, 允许跳过任意前置节点
     * @param event 合成事件
     */
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        var result = event.getCrafting();
        if (result.is(EtItems.GRASS_ROPE.get())) {
            record(player, Entry.ROPE);
        } else if (result.is(EtItems.FLINT_KNIFE.get())) {
            record(player, Entry.KNIFE);
        } else if (result.is(EtItems.FLINT_AXE.get())) {
            record(player, Entry.AXE);
        } else if (result.is(Items.CRAFTING_TABLE)) {
            record(player, Entry.BENCH);
        } else if (result.is(Items.CAMPFIRE)) {
            record(player, Entry.CAMP);
        }
    }

    /**
     * 首次完成节点时写入玩家存档并推送提示
     * @param player 玩家
     * @param entry 手记节点
     */
    public static void record(Player player, Entry entry) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        CompoundTag data = progress(player);
        String key = Erhiotech.id(entry.id).toString();
        if (!data.getBoolean(key)) {
            data.putBoolean(key, true);
            sync(serverPlayer);
            player.displayClientMessage(Component.translatable("journal.erhiotech.updated",
                    Component.translatable("journal.erhiotech." + entry.id + ".title"), Component.keybind("key.erhiotech.journal")), true);
        }
    }

    /**
     * 将持久化节点打包发送给对应玩家
     * @param player 服务端玩家
     */
    private static void sync(ServerPlayer player) {
        CompoundTag data = progress(player);
        int flags = 0;
        for (Entry entry : Entry.values()) {
            if (data.getBoolean(Erhiotech.id(entry.id).toString())) {
                flags |= entry.bit;
            }
        }
        PacketDistributor.sendToPlayer(player, new EngineeringJournal(flags));
    }

    /**
     * 获取死亡后保留的玩家进度
     * @param player 玩家
     * @return 进度数据
     */
    private static CompoundTag progress(Player player) {
        CompoundTag root = player.getPersistentData();
        if (!root.contains(Player.PERSISTED_NBT_TAG)) {
            root.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
        }
        return root.getCompound(Player.PERSISTED_NBT_TAG);
    }
}
