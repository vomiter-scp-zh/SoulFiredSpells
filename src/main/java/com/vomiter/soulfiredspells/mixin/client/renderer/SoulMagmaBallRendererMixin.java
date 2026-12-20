package com.vomiter.soulfiredspells.mixin.client.renderer;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireBomb;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.MagmaBallRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = MagmaBallRenderer.class, remap = false)
public abstract class SoulMagmaBallRendererMixin {
    @WrapMethod(method = "getSwirlTextureLocation")
    private ResourceLocation sfs$getSwirl(FireBomb entity, Operation<ResourceLocation> original){
        var originalTexture = original.call(entity);

        if (entity.getType().equals(SFSEntities.SOUL_MAGMA_BALL.get())){
            return SoulFireTextures.texture(originalTexture);
        }

        return originalTexture;
    }
}
