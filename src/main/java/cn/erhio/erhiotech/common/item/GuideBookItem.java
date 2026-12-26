package cn.erhio.erhiotech.common.item;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.item.BasicItem;
import guideme.GuidesCommon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GuideBookItem extends BasicItem {
	public GuideBookItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		if (level.isClientSide()) {
			GuidesCommon.openGuide(player, EtApis.loadResource("guide"));
			return InteractionResultHolder.sidedSuccess(stack, true);
		}

		return InteractionResultHolder.success(stack);
	}
}