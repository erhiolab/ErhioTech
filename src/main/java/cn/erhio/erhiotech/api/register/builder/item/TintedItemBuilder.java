package cn.erhio.erhiotech.api.register.builder.item;

import cn.erhio.erhiotech.api.register.EtRegistrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;
import top.matcha.material_core.common.material.MaterialDefinition;

import java.util.function.IntSupplier;
import java.util.function.Supplier;

/**
 * @author Erhai_lake
 */
public abstract class TintedItemBuilder<T extends Item, B extends TintedItemBuilder<T, B>> {
	private final EtItemBuilder<T, EtRegistrate> item;
	private IntSupplier headColor;

	// 工具头单独显示时位于第零层
	protected TintedItemBuilder(EtItemBuilder<T, EtRegistrate> item, int headLayer) {
		this.item = item;
		item.color(() -> {
			return () -> {
				return (stack, layer) -> {
					if (layer == headLayer && headColor != null) {
						return headColor.getAsInt() | 0xFF000000;
					}
					return baseColor(layer);
				};
			};
		});
	}

	protected abstract B self();

	protected int baseColor(int layer) {
		return -1;
	}

	// 使用固定的工具头颜色
	public B color(int color) {
		headColor = () -> {
			return color;
		};
		return self();
	}

	// 延迟读取 Material-Core 主色, 避免早于材料注册事件取值
	public B material(Supplier<MaterialDefinition> material) {
		headColor = () -> {
			return material.get().primaryColor();
		};
		return self();
	}

	public B lang(String name) {
		item.lang(name);
		return self();
	}

	// 允许继续使用 Registrate 的原生配置
	public ItemBuilder<T, EtRegistrate> builder() {
		return item;
	}

	public ItemEntry<T> register() {
		return item.register();
	}
}