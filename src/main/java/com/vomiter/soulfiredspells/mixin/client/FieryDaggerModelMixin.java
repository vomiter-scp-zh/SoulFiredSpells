package com.vomiter.soulfiredspells.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import io.redspace.ironsspellbooks.entity.spells.fiery_dagger.FieryDaggerEntity;
import io.redspace.ironsspellbooks.entity.spells.fiery_dagger.FieryDaggerModel;
import io.redspace.ironsspellbooks.render.RenderHelper;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = FieryDaggerModel.class, remap = false)
public class FieryDaggerModelMixin {
    @WrapMethod(method = "getTextureResource(Lio/redspace/ironsspellbooks/entity/spells/fiery_dagger/FieryDaggerEntity;)Lnet/minecraft/resources/ResourceLocation;")
    private ResourceLocation sfs$texture(FieryDaggerEntity entity, Operation<ResourceLocation> original) {
        var texture = original.call(entity);
        return ICompatEntitySoulMarker.isSoul(entity) ? SoulFireTextures.texture(texture) : texture;
    }

    // ISS's model uses the hardcoded TEXTURE instead of the supplied texture argument.
    @WrapMethod(method = "getRenderType(Lio/redspace/ironsspellbooks/entity/spells/fiery_dagger/FieryDaggerEntity;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;")
    private RenderType sfs$render(FieryDaggerEntity entity, ResourceLocation texture, Operation<RenderType> original) {
        return ICompatEntitySoulMarker.isSoul(entity) ? RenderHelper.CustomerRenderType.magic(SoulFireTextures.texture(FieryDaggerModel.TEXTURE))
                : original.call(entity, texture);
    }
}
