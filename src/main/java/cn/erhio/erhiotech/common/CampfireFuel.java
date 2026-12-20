package cn.erhio.erhiotech.common;

import cn.erhio.erhiotech.common.register.EtItems;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * @author Erhai_lake
 */
public final class CampfireFuel {
    /**
     * 点燃时记录熄灭时刻, 未点燃时记录已有燃料的刻数
     */
    public static final String TIMER = "erhiotech:campfire_ticks";

    /**
     * 最大燃烧时长为一个完整的游戏昼夜
     */
    private static final int LIMIT = 24_000;

    /**
     * 私有构造函数
     */
    private CampfireFuel() {
    }

    /**
     * 计算单个燃料提供的时间
     * @param stack 燃料
     * @return 秒数
     */
    public static int seconds(ItemStack stack) {
        if (stack.is(EtItems.PLANT_FIBER.get())) {
            return 15;
        }
        if (stack.is(Items.STICK)) {
            return 30;
        }
        if (stack.is(ItemTags.PLANKS)) {
            return 45;
        }
        if (stack.is(ItemTags.LOGS)) {
            return 90;
        }
        return stack.is(ItemTags.COALS) ? 180 : 0;
    }

    /**
     * 获取剩余燃料
     * @param fire 篝火
     * @return 剩余游戏刻数
     */
    public static long remaining(CampfireBlockEntity fire) {
        var data = fire.getPersistentData();
        if (!data.contains(TIMER)) {
            return 30 * 20;
        }
        long timer = data.getLong(TIMER);
        return timer > 0 ? Math.max(0, timer - fire.getLevel().getGameTime()) : -timer;
    }

    /**
     * 将剩余燃料转换为分秒显示, 不足一秒时向上取整
     * @param fire 营火
     * @return 两位分钟和两位秒数
     */
    public static String formatRemaining(CampfireBlockEntity fire) {
        long seconds = (remaining(fire) + 19) / 20;
        long minutes = seconds / 60;
        long remainder = seconds % 60;
        return (minutes < 10 ? "0" : "") + minutes + ":" + (remainder < 10 ? "0" : "") + remainder;
    }

    /**
     * 投入燃料, 熄灭时用负值存放待点燃的刻数
     * @param fire 篝火
     * @param seconds 增加的秒数
     * @return 是否消耗燃料
     */
    public static boolean add(CampfireBlockEntity fire, int seconds) {
        long ticks = remaining(fire);
        if (ticks >= LIMIT || seconds <= 0) {
            return false;
        }
        ticks = Math.min(LIMIT, ticks + seconds * 20L);
        save(fire, fire.getBlockState().getValue(CampfireBlock.LIT) ? fire.getLevel().getGameTime() + ticks : -ticks);
        return true;
    }

    /**
     * 点燃有燃料的篝火
     * @param fire 篝火
     * @param player 玩家
     * @return 是否点燃成功
     */
    public static boolean ignite(CampfireBlockEntity fire, Player player) {
        long ticks = remaining(fire);
        if (ticks == 0) {
            player.displayClientMessage(Component.translatable("message.erhiotech.needs_fuel"), true);
            return false;
        }
        Level level = fire.getLevel();
        save(fire, level.getGameTime() + ticks);
        level.setBlockAndUpdate(fire.getBlockPos(), fire.getBlockState().setValue(CampfireBlock.LIT, true));
        return true;
    }

    /**
     * 处理自然燃尽和其他方式点火
     * @param fire 篝火
     * @return 是否继续烹饪
     */
    public static boolean tick(CampfireBlockEntity fire) {
        Level level = fire.getLevel();
        long ticks = remaining(fire);
        if (ticks == 0) {
            BlockState state = fire.getBlockState();
            CampfireBlock.dowse(null, level, fire.getBlockPos(), state);
            save(fire, 0);
            level.setBlockAndUpdate(fire.getBlockPos(), state.setValue(CampfireBlock.LIT, false));
            return false;
        }
        if (fire.getPersistentData().getLong(TIMER) <= 0) {
            save(fire, level.getGameTime() + ticks);
        }
        return true;
    }

    /**
     * 铲灭或浸水后暂停消耗剩余燃料
     * @param fire 篝火
     */
    public static void pause(CampfireBlockEntity fire) {
        if (fire.getPersistentData().getLong(TIMER) > 0) {
            save(fire, -remaining(fire));
        }
    }

    /**
     * 持久化计时并通知客户端
     * @param fire 篝火
     * @param timer 计时值
     */
    private static void save(CampfireBlockEntity fire, long timer) {
        fire.getPersistentData().putLong(TIMER, timer);
        fire.setChanged();
        BlockState state = fire.getBlockState();
        fire.getLevel().sendBlockUpdated(fire.getBlockPos(), state, state, 2);
    }
}
