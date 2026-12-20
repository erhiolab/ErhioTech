package cn.erhio.erhiotech.common;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.WrittenBookContent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Erhai_lake
 */
public final class EngineeringJournal {
    /**
     * 手记标识
     */
    private static final String JOURNAL = "erhiotech:journal";

    /**
     * 首次生火记录
     */
    private static final String FIRE = "erhiotech:first_fire";

    /**
     * 私有构造函数
     */
    private EngineeringJournal() {
    }

    /**
     * 首次进入世界时发放手记
     * @param event 玩家登录事件
     */
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (!progress(player).getBoolean(JOURNAL)) {
            update(player);
        }
    }

    /**
     * 首次点火时补写手记
     * @param player 玩家
     */
    public static void recordFire(Player player) {
        CompoundTag data = progress(player);
        if (!data.getBoolean(FIRE)) {
            data.putBoolean(FIRE, true);
            update(player);
            player.displayClientMessage(Component.translatable("message.erhiotech.first_fire"), true);
        }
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

    /**
     * 按玩家进度生成书页, 优先更新随身手记
     * @param player 玩家
     */
    private static void update(Player player) {
        CompoundTag data = progress(player);
        List<Filterable<Component>> pages = new ArrayList<>();
        pages.add(Filterable.passThrough(Component.translatable("journal.erhiotech.landing")));
        pages.add(Filterable.passThrough(Component.translatable("journal.erhiotech.tools")));
        if (data.getBoolean(FIRE)) {
            pages.add(Filterable.passThrough(Component.translatable("journal.erhiotech.fire")));
        }

        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(
                Filterable.passThrough("工程手记"), player.getGameProfile().getName(), 0, pages, true));
        book.set(DataComponents.CUSTOM_NAME, Component.translatable("journal.erhiotech.title"));
        CustomData.update(DataComponents.CUSTOM_DATA, book, tag -> tag.putBoolean(JOURNAL, true));
        data.putBoolean(JOURNAL, true);

        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.is(Items.WRITTEN_BOOK) && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).contains(JOURNAL)) {
                inventory.setItem(i, book);
                return;
            }
        }
        if (!player.addItem(book)) {
            player.drop(book, false);
        }
    }
}
