package cn.erhio.erhiotech.api.block;

import cn.erhio.erhiotech.api.client.tooltip.ClientTooltips;
import cn.erhio.erhiotech.api.client.tooltip.TooltipsContext;
import com.tterrag.registrate.util.RegistrateDistExecutor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BasicBlockItem extends BlockItem {
	public BasicBlockItem(Block block, Properties properties) {
		super(block, properties);
	}

	protected InteractionResult useOtherItem(@NotNull Item item, @NotNull UseOnContext context) {
		ItemStack stack = item.getDefaultInstance();

		BlockHitResult result = new BlockHitResult(
				context.getClickLocation(),
				context.getClickedFace(),
				context.getClickedPos(),
				false
		);

		UseOnContext newContext = new UseOnContext(
				context.getLevel(),
				context.getPlayer(),
				context.getHand(),
				stack,
				result
		);

		return item.useOn(newContext);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		RegistrateDistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> {
			return () -> {
				ClientTooltips.render(this, stack, context.level(), tooltip, flag);
			};
		});
	}

	@OnlyIn(Dist.CLIENT)
	public void addTooltips(TooltipsContext context) {
	}
}