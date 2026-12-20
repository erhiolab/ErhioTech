package cn.erhio.erhiotech.mixin;

import cn.erhio.erhiotech.common.CampfireFuel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author Erhai_lake
 */
@Mixin(CampfireBlockEntity.class)
public abstract class CampfireBlockEntityMixin {
    /**
     * 燃料耗尽时停止本刻烹饪
     * @param level 世界
     * @param pos 篝火坐标
     * @param state 方块状态
     * @param fire 篝火
     * @param callback 烹饪回调
     */
    @Inject(method = "cookTick", at = @At("HEAD"), cancellable = true)
    private static void erhiotech$burn(Level level, BlockPos pos, BlockState state, CampfireBlockEntity fire, CallbackInfo callback) {
        if (state.is(Blocks.CAMPFIRE) && !CampfireFuel.tick(fire)) {
            callback.cancel();
        }
    }

    /**
     * 篝火被主动熄灭后保留未消耗的燃料
     * @param callback 熄灭回调
     */
    @Inject(method = "dowse", at = @At("HEAD"))
    private void erhiotech$pause(CallbackInfo callback) {
        CampfireBlockEntity fire = (CampfireBlockEntity) (Object) this;
        if (fire.getLevel() != null && !fire.getLevel().isClientSide && fire.getBlockState().is(Blocks.CAMPFIRE)) {
            CampfireFuel.pause(fire);
        }
    }

    /**
     * 只将燃烧计时附加到原版烹饪物品同步包
     * @param registries 注册表
     * @param callback 更新数据
     */
    @Inject(method = "getUpdateTag", at = @At("RETURN"))
    private void erhiotech$sync(HolderLookup.Provider registries, CallbackInfoReturnable<CompoundTag> callback) {
        CampfireBlockEntity fire = (CampfireBlockEntity) (Object) this;
        if (fire.getBlockState().is(Blocks.CAMPFIRE)) {
            CompoundTag tag = callback.getReturnValue();
            CompoundTag data = tag.getCompound("NeoForgeData");
            // 未设置计时表示新营火仍有初始燃料, 零值专指燃尽.
            if (fire.getPersistentData().contains(CampfireFuel.TIMER)) {
                data.putLong(CampfireFuel.TIMER, fire.getPersistentData().getLong(CampfireFuel.TIMER));
            }
            tag.put("NeoForgeData", data);
        }
    }
}
