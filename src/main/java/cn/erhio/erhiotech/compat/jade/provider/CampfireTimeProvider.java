package cn.erhio.erhiotech.compat.jade.provider;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.gameplay.CampfireFuel;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class CampfireTimeProvider implements IBlockComponentProvider {
	/**
	 * 在普通营火的原有信息下追加可燃时长
	 *
	 * @param tooltip  方块提示框
	 * @param accessor 当前方块访问器
	 * @param config   Jade 插件配置
	 */
	@Override
	public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
		BlockState state = accessor.getBlockState();
		if (!state.is(Blocks.CAMPFIRE) || !(accessor.getBlockEntity() instanceof CampfireBlockEntity fire)) {
			return;
		}

		boolean lit = state.getValue(CampfireBlock.LIT);
		String key = lit ? EtTranKeys.TOOLTIP_BURN_REMAINING : EtTranKeys.TOOLTIP_BURN_AVAILABLE;
		MutableComponent time = Component.literal(CampfireFuel.formatRemaining(fire))
				.withStyle(lit ? ChatFormatting.GOLD : ChatFormatting.GRAY);
		tooltip.add(Component.translatable(key, time));
	}

	@Override
	public ResourceLocation getUid() {
		return EtApis.loadResource("campfire_time");
	}
}