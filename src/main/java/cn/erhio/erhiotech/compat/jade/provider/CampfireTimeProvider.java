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

/**
 * 普通营火的 Jade 燃料提示
 */
public class CampfireTimeProvider implements IBlockComponentProvider {
	/**
	 * 显示普通营火的可燃时长或剩余燃烧时间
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

	/**
	 * 提供营火燃料提示的标识
	 *
	 * @return Jade 组件 ID
	 */
	@Override
	public ResourceLocation getUid() {
		return EtApis.loadResource("campfire_time");
	}
}