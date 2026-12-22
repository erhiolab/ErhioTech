package cn.erhio.erhiotech.api.register.builder.item;

import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import com.tterrag.registrate.builders.ItemBuilder;
import net.minecraft.world.item.Item;

/**
 * @author Erhai_lake
 */
public class ToolBuilder<T extends Item> extends TintedItemBuilder<T, ToolBuilder<T>> {
	private int handleColor = 0xFFFFFFFF;

	// 成品使用柄和头两层, 仅成品加入工具标签
	public ToolBuilder(ItemBuilder<T, EtRegistrate> item, ToolType type) {
		super(item, 1);
		item.model(ItemModelGen.layeredTool(type.getHandle(), type.getHead()))
				.tab(EtCreativeTabs.TOOLS.getKey())
				.tag(type.getTag());
	}

	@Override
	protected ToolBuilder<T> self() {
		return this;
	}

	@Override
	protected int baseColor(int layer) {
		return layer == 0 ? handleColor : -1;
	}

	// 单独调整把柄颜色
	public ToolBuilder<T> handleColor(int color) {
		handleColor = color | 0xFF000000;
		return this;
	}
}