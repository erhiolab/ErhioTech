package cn.erhio.erhiotech.utils.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

@FunctionalInterface
public interface IMiningType {
	@Nullable
	ResourceLocation id();

	@Nullable
	default TagKey<Block> tag() {
		ResourceLocation id = id();
		return id == null ? null : TagKey.create(Registries.BLOCK, id);
	}

	default boolean hasTag() {
		return id() != null;
	}

	static IMiningType of(ResourceLocation tag) {
		Objects.requireNonNull(tag, "tag");
		return () -> tag;
	}

	static IMiningType of(TagKey<Block> tag) {
		Objects.requireNonNull(tag, "tag");
		return tag::location;
	}
}