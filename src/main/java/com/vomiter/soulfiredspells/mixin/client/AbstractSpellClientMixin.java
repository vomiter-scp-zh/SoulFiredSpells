package com.vomiter.soulfiredspells.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.config.SFSClientConfig;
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
        var originalResource = original.call();
        if (!SFSClientConfig.RECOLOR_SPELL_ICONS.get() || getSchoolType() != SchoolRegistry.FIRE.get()) {
            return originalResource;
        }
        var player = Minecraft.getInstance().player;
        return player != null && SoulConversionHelpers.findSoulFlameConverter(player).isPresent()
                ? SoulFireTextures.texture(originalResource)
                : originalResource;
    }
}
