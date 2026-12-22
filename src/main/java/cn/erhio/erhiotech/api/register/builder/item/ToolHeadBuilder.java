package cn.erhio.erhiotech.api.register.builder.item;

import cn.erhio.erhiotech.api.client.model.ItemModelGen;
import cn.erhio.erhiotech.api.item.BasicItem;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.erhio.erhiotech.common.register.EtCreativeTabs;
import cn.erhio.erhiotech.tags.EtItemTags;

/**
 * @author Erhai_lake
 */
public class ToolHeadBuilder extends TintedItemBuilder<BasicItem, ToolHeadBuilder> {
	@Override
	protected ToolHeadBuilder self() {
		return this;
	}

	// 零件放入主标签页, 不继承成品的工具标签
	public ToolHeadBuilder(EtItemBuilder<BasicItem, EtRegistrate> item, ToolType type) {
		super(item, 0);
		item.model(ItemModelGen.toolHead(type.getHead(), type.getScale(), type.getOffsetX(), type.getOffsetY()))
				.tab(EtCreativeTabs.MAIN.getKey())
				.tag(EtItemTags.TOOL_HEADS, type.getHeadTag());
	}
}