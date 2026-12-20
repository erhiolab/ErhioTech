package cn.erhio.erhiotech.mixin.client;

import cn.erhio.erhiotech.common.CampfireFuel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.CampfireRenderer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author Erhai_lake
 */
@Mixin(CampfireRenderer.class)
public abstract class CampfireRendererMixin {
    /**
     * 在附近燃烧的篝火上方绘制剩余时间
     * @param fire 篝火
     * @param partialTick 部分游戏刻
     * @param pose 姿态矩阵
     * @param buffers 渲染缓冲
     * @param light 光照
     * @param overlay 叠加层
     * @param callback 渲染回调
     */
    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/CampfireBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("TAIL"))
    private void erhiotech$renderTime(CampfireBlockEntity fire, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay, CallbackInfo callback) {
        var state = fire.getBlockState();
        var client = Minecraft.getInstance();
        var camera = client.gameRenderer.getMainCamera();
        if (!state.is(Blocks.CAMPFIRE) || !state.getValue(CampfireBlock.LIT) || client.options.hideGui
                || !fire.getBlockPos().closerToCenterThan(camera.getPosition(), 10)) {
            return;
        }
        long seconds = (CampfireFuel.remaining(fire) + 19) / 20;
        String text = (seconds < 600 ? "0" : "") + seconds / 60 + ":" + (seconds % 60 < 10 ? "0" : "") + seconds % 60;
        Font font = client.font;
        pose.pushPose();
        pose.translate(0.5, 1.25, 0.5);
        pose.mulPose(camera.rotation());
        // 沿用原版名称标签的朝向, 向镜头偏移以避开烟柱.
        pose.translate(0, 0, 0.35);
        pose.scale(0.025F, -0.025F, 0.025F);

        // 背板沿镜头方向后退半个字体像素, 避免与数字争夺同一深度.
        float halfWidth = font.width(text) / 2.0F;
        float edge = halfWidth + 1;
        var matrix = pose.last().pose();
        var background = buffers.getBuffer(RenderType.textBackground());
        background.addVertex(matrix, -edge, font.lineHeight, -0.5F).setColor(0xA0000000).setLight(LightTexture.FULL_BRIGHT);
        background.addVertex(matrix, edge, font.lineHeight, -0.5F).setColor(0xA0000000).setLight(LightTexture.FULL_BRIGHT);
        background.addVertex(matrix, edge, -1, -0.5F).setColor(0xA0000000).setLight(LightTexture.FULL_BRIGHT);
        background.addVertex(matrix, -edge, -1, -0.5F).setColor(0xA0000000).setLight(LightTexture.FULL_BRIGHT);

        // 只绘制一次字形, 关闭字体自带的阴影和背景.
        font.drawInBatch(text, -halfWidth, 0, 0xFFFFD18B, false, matrix,
                buffers, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
        pose.popPose();
    }
}
