package com.vomiter.soulfiredspells.mixin.compat.hazen.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import net.hazen.hazennstuff.Entity.Spells.Fire.ScorchingSlash.ScorchingBlade;
import net.hazen.hazennstuff.Entity.Spells.Fire.ScorchingSlash.ScorchingBladeEmissiveLayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ScorchingBladeEmissiveLayer.class, remap = false)
public class ScorchingBladeEmissiveMixin {
    @WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/hazen/hazennstuff/Entity/Spells/Fire/ScorchingSlash/ScorchingBlade;Lsoftware/bernie/geckolib/cache/object/BakedGeoModel;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/VertexConsumer;FII)V", at = @At(value = "INVOKE",
            target = "Lnet/hazen/hazennstuff/Entity/Spells/Fire/ScorchingSlash/ScorchingBladeEmissiveLayer;glowRenderType(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType sfs$glow(ResourceLocation texture, Operation<RenderType> original,
                                @Local(argsOnly = true) ScorchingBlade entity) {
        return original.call(ICompatEntitySoulMarker.isSoul(entity) ? SoulFireTextures.texture(texture) : texture);
    }
}
