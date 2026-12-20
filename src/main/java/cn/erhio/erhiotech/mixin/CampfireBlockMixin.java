package cn.erhio.erhiotech.mixin;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author Erhai_lake
 */
@Mixin(CampfireBlock.class)
public abstract class CampfireBlockMixin {
    /**
     * 普通篝火放置时不自动点燃
     * @param context 放置上下文
     * @param callback 放置状态
     */
    @Inject(method = "getStateForPlacement", at = @At("RETURN"), cancellable = true)
    private void erhiotech$placeUnlit(BlockPlaceContext context, CallbackInfoReturnable<BlockState> callback) {
        BlockState state = callback.getReturnValue();
        if (state != null && state.is(Blocks.CAMPFIRE)) {
            callback.setReturnValue(state.setValue(CampfireBlock.LIT, false));
        }
    }
}
