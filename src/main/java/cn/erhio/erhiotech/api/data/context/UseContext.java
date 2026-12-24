package cn.erhio.erhiotech.api.data.context;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

@Getter
@AllArgsConstructor
public class UseContext {
	private final Level level;
	private final BlockPos pos;
	private final Player player;
	private final InteractionHand hand;
	private final BlockState state;
	private final BlockHitResult result;

	public boolean isClient() {
		return level.isClientSide();
	}

	public Item getItem() {
		return getStack().getItem();
	}

	public ItemStack getStack() {
		return player.getItemInHand(hand);
	}
}