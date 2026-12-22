package com.vomiter.soulfiredspells.mixin.compat.apprentice.thermal_slice;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.apprentice.ApprenticeEntitySoulMarker;
import jp.aquafactory.apprenticecodex.spell.thermalslice.ThermalSliceKatanaEntity;
import jp.aquafactory.apprenticecodex.spell.thermalslice.ThermalSliceKatanaRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ThermalSliceKatanaRenderer.class)
public abstract class ThermalSliceRendererMixin {
    @WrapMethod(method = "spawnFlameParticle", remap = false)
    private static void sfs$bladeTrail(ThermalSliceKatanaEntity entity, Vec3 position, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(((ApprenticeEntitySoulMarker) entity).sfs$isSoul())) {
            original.call(entity, position);
        }
    }

    @WrapOperation(
            method = "renderRecursively(Lcom/mojang/blaze3d/vertex/PoseStack;Ljp/aquafactory/apprenticecodex/spell/thermalslice/ThermalSliceKatanaEntity;Lsoftware/bernie/geckolib/cache/object/GeoBone;Lnet/minecraft/client/renderer/RenderType;Lnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/VertexConsumer;ZFIII)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;entityTranslucent(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;")
    )
    private RenderType sfs$thermalBladeTexture(
            ResourceLocation location, Operation<RenderType> original, @Local ThermalSliceKatanaEntity katana) {
        var visual = (ApprenticeEntitySoulMarker) katana;
        return original.call(visual.sfs$isSoul() ? SoulFireTextures.texture(location) : location);
    }
}
