package com.vomiter.soulfiredspells.mixin.compat.apprentice.magic_spear;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.vomiter.soulfiredspells.client.texture.SoulFirePalette;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import jp.aquafactory.apprenticecodex.renderer.ApprenticeRenderTypes;
import jp.aquafactory.apprenticecodex.spell.magicspear.MagicSpearMissileEntity;
import jp.aquafactory.apprenticecodex.spell.magicspear.MagicSpearMissileRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = MagicSpearMissileRenderer.class, remap = false)
public class MagicSpearRendererMixin {
    @Shadow
    @Final
    private RenderType emissiveRenderType;

    @Unique
    private RenderType sfs$emissiveRenderType = null;

    @Shadow
    @Final
    private static ResourceLocation MISSILE_TEXTURE;

    @WrapOperation(method = "render(Ljp/aquafactory/apprenticecodex/spell/magicspear/MagicSpearMissileEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Ljp/aquafactory/apprenticecodex/spell/magicspear/MagicSpearMissileRenderer;drawCube(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;FFFFFZ)V"))
    private void sfs$drawCube(PoseStack poseStack, VertexConsumer buffer, float size, float alpha, float red, float green, float blue, boolean scaleRgbByAlpha, Operation<Void> original, @Local(argsOnly = true)MagicSpearMissileEntity spear){
        int abgr = 0xFF000000
                | (Math.round(blue * 255F) << 16)
                | (Math.round(green * 255F) << 8)
                | Math.round(red * 255F);
        int mapped = SoulFirePalette.recolorAbgr(abgr);
        if (((ICompatEntitySoulMarker)spear).sfs$isSoul()) original.call(poseStack, buffer, size, alpha,
                (mapped & 0xFF) / 255F,
                ((mapped >>> 8) & 0xFF) / 255F,
                ((mapped >>> 16) & 0xFF) / 255F,
                scaleRgbByAlpha);
        else {
            original.call(poseStack, buffer, size, alpha, red, green, blue, scaleRgbByAlpha);
        }
    }

    @WrapOperation(method = "renderRecursively(Lcom/mojang/blaze3d/vertex/PoseStack;Ljp/aquafactory/apprenticecodex/spell/magicspear/MagicSpearMissileEntity;Lsoftware/bernie/geckolib/cache/object/GeoBone;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZFIIFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;", remap = true))
    private VertexConsumer sfs$getBuffer(MultiBufferSource instance, RenderType renderType, Operation<VertexConsumer> original, @Local(argsOnly = true) MagicSpearMissileEntity entity){
        if (renderType == emissiveRenderType && ((ICompatEntitySoulMarker)entity).sfs$isSoul()){
            if (sfs$emissiveRenderType == null){
                sfs$emissiveRenderType = ApprenticeRenderTypes.entityAdditiveGlowNoCull("magic_spear_missile_core_additive", SoulFireTextures.texture(MISSILE_TEXTURE));
            }
            return original.call(instance, sfs$emissiveRenderType);
        }

        return original.call(instance, renderType);
    }
}
