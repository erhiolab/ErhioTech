package cn.erhio.erhiotech.compat.jade;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.CampfireFuel;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.config.IPluginConfig;

/**
 * @author Erhai_lake
 */
@WailaPlugin
public final class EtJadePlugin implements IWailaPlugin, IBlockComponentProvider {
    /**
     * 营火燃烧时间提示标识
     */
    private static final ResourceLocation CAMPFIRE_TIME = Erhiotech.id("campfire_time");

    /**
     * 注册营火信息提示
     * @param registration Jade 客户端注册器
     */
    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(this, CampfireBlock.class);
    }

    /**
     * 获取提示标识
     * @return Jade 配置项标识
     */
    @Override
    public ResourceLocation getUid() {
        return CAMPFIRE_TIME;
    }

    /**
     * 在普通营火的原有信息下追加可燃时长
     * @param tooltip 方块提示框
     * @param accessor 当前方块访问器
     * @param config Jade 插件配置
     */
    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        var state = accessor.getBlockState();
        if (!state.is(Blocks.CAMPFIRE) || !(accessor.getBlockEntity() instanceof CampfireBlockEntity fire)) {
            return;
        }

        boolean lit = state.getValue(CampfireBlock.LIT);
        String key = lit ? "tooltip.erhiotech.burn_remaining" : "tooltip.erhiotech.burn_available";
        var time = Component.literal(CampfireFuel.formatRemaining(fire)).withStyle(lit ? ChatFormatting.GOLD : ChatFormatting.GRAY);
        tooltip.add(Component.translatable(key, time));
    }
}
