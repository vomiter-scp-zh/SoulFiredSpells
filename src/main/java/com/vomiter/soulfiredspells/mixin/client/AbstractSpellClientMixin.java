package com.vomiter.soulfiredspells.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AbstractSpell.class)
public abstract class AbstractSpellClientMixin {
    @Shadow
    public abstract SchoolType getSchoolType();

    @WrapMethod(method = "getSpellIconResource")
    private ResourceLocation sfs$getSpellIconResource(Operation<ResourceLocation> original){
        boolean isFire = getSchoolType() == SchoolRegistry.FIRE.get();
        boolean isWearingConverter = SoulConversionHelpers.findSoulFlameConverter(Minecraft.getInstance().player).isPresent();
        var originalResource = original.call();
        return isFire && isWearingConverter? SoulFireTextures.texture(originalResource): originalResource;
    }
}
