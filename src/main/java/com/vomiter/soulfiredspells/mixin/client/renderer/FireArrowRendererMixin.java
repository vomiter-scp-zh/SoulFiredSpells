package com.vomiter.soulfiredspells.mixin.client.renderer;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = FireArrowRenderer.class, remap = false)
public class FireArrowRendererMixin {
    @WrapOperation(
            method = "renderModel",
            at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/entity/spells/fire_arrow/FireArrowRenderer;getTextureLocation()Lnet/minecraft/resources/ResourceLocation;")
    )
    private static ResourceLocation sfs$getTextureId(Operation<ResourceLocation> original){
        return SFSFlag.shouldConvert()? SoulFireTextures.texture(original.call()): original.call();
    }

}
