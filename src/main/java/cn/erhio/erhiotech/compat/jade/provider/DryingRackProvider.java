package cn.erhio.erhiotech.compat.jade.provider;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.common.block.drying_rack.DryingRackBlockEntity;
import cn.erhio.erhiotech.compat.jade.element.DryingSlotElement;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.JadeIds;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElement;

import java.util.ArrayList;
import java.util.List;

/**
 * 晾晒架的 Jade 槽位进度提示
 */
public class DryingRackProvider implements IBlockComponentProvider {
	/**
	 * 按层显示晾晒架上的物品, 剩余秒数和完成状态
	 *
	 * @param tooltip  方块提示框
	 * @param accessor 当前方块访问器
	 * @param config   Jade 插件配置
	 */
	@Override
	public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
		if (!(accessor.getBlockEntity() instanceof DryingRackBlockEntity rack)) {
			return;
		}
		tooltip.remove(JadeIds.UNIVERSAL_ITEM_STORAGE);
		int layers = rack.slotCount() / DryingRackBlockEntity.LAYER_SLOTS;

		for (int layer = 0; layer < layers; layer++) {
			List<IElement> line = new ArrayList();
			int base = layer * DryingRackBlockEntity.LAYER_SLOTS;

			for (int slot = base; slot < base + DryingRackBlockEntity.LAYER_SLOTS; slot++) {
				ItemStack stack = rack.getStack(slot);
				if (stack.isEmpty()) {
					continue;
				}
				line.add(new DryingSlotElement(stack, rack.isFinished(slot) ? null : label(rack, slot)));
			}
			if (line.isEmpty()) {
				continue;
			}
			tooltip.add(line);
		}
	}

	/**
	 * 生成指定槽位的剩余时间文本
	 *
	 * @param rack 晾晒架方块实体
	 * @param slot 槽位下标
	 * @return 本地化的剩余秒数文本
	 */
	private String label(DryingRackBlockEntity rack, int slot) {
		return Component.translatable(
				EtTranKeys.TOOLTIP_DRYING_SECONDS,
				seconds(rack.remaining(slot))
		).getString();
	}

	/**
	 * 将剩余游戏刻数向上取整为秒
	 *
	 * @param ticks 剩余游戏刻数
	 * @return 非负的剩余秒数
	 */
	private int seconds(int ticks) {
		return Math.max(0, (ticks + 19) / 20);
	}

	/**
	 * 安排在通用物品存储提示之后执行
	 *
	 * @return Jade 组件优先级
	 */
	@Override
	public int getDefaultPriority() {
		return 2000;
	}

	/**
	 * 提供晾晒架提示的标识
	 *
	 * @return Jade 组件 ID
	 */
	@Override
	public ResourceLocation getUid() {
		return EtApis.loadResource("drying_rack");
	}
}