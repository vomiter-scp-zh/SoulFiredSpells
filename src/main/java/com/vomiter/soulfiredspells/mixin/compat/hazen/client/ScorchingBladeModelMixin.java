package com.vomiter.soulfiredspells.mixin.compat.hazen.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import net.hazen.hazennstuff.Entity.Spells.Fire.ScorchingSlash.ScorchingBlade;
import net.hazen.hazennstuff.Entity.Spells.Fire.ScorchingSlash.ScorchingBladeModel;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = ScorchingBladeModel.class, remap = false)
public class ScorchingBladeModelMixin {
    @WrapMethod(method = "getTextureResource(Lnet/hazen/hazennstuff/Entity/Spells/Fire/ScorchingSlash/ScorchingBlade;)Lnet/minecraft/resources/ResourceLocation;")
    private ResourceLocation sfs$texture(ScorchingBlade entity, Operation<ResourceLocation> original) {
        var texture = original.call(entity);
        return ICompatEntitySoulMarker.isSoul(entity) ? SoulFireTextures.texture(texture) : texture;
    }
}
