package cn.erhio.erhiotech.utils.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

/**
 * 挖掘类型接口
 */
@FunctionalInterface
public interface IMiningType {
	@Nullable
	ResourceLocation id();

	/**
	 * @return 挖掘类型的标签
	 */
	@Nullable
	default TagKey<Block> tag() {
		ResourceLocation id = id();
		return id == null ? null : TagKey.create(Registries.BLOCK, id);
	}

	/**
	 * @return 是否有标签
	 */
	default boolean hasTag() {
		return id() != null;
	}

	/**
	 * @param tag 挖掘类型的资源定位符
	 * @return 挖掘类型
	 */
	static IMiningType of(ResourceLocation tag) {
		Objects.requireNonNull(tag, "tag");
		return () -> tag;
	}

	/**
	 * 根据标签获取挖掘类型
	 *
	 * @param tag 挖掘类型的标签
	 * @return 挖掘类型
	 */
	static IMiningType of(TagKey<Block> tag) {
		Objects.requireNonNull(tag, "tag");
		return tag::location;
	}
}