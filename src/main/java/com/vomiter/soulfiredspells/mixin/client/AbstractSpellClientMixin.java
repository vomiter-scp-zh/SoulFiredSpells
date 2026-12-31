package com.vomiter.soulfiredspells.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.config.SFSClientConfig;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = AbstractSpell.class, remap = false)
public abstract class AbstractSpellClientMixin {
    @WrapMethod(method = "getSpellIconResource")
    private ResourceLocation sfs$getSpellIconResource(Operation<ResourceLocation> original){
        var originalResource = original.call();
        if (!SFSClientConfig.RECOLOR_SPELL_ICONS.get() || !SoulConversionHelpers.canConvertFireMagic((AbstractSpell) (Object) this)) {
            return originalResource;
        }
        var player = Minecraft.getInstance().player;
        return player != null && SoulConversionHelpers.findSoulFlameConverter(player).isPresent()
                ? SoulFireTextures.texture(originalResource)
                : originalResource;
    }
}
