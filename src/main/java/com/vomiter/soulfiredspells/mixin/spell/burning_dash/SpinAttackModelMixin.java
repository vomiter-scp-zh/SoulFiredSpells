package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMob;
import io.redspace.ironsspellbooks.entity.spells.SpinAttackModel;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = SpinAttackModel.class, remap = false)
public class SpinAttackModelMixin {
    @WrapMethod(method = "getTextureResource(Lio/redspace/ironsspellbooks/entity/mobs/abstract_spell_casting_mob/AbstractSpellCastingMob;)Lnet/minecraft/resources/ResourceLocation;")
    private ResourceLocation sfs$getResource(AbstractSpellCastingMob object, Operation<ResourceLocation> original){
        SoulFireTextures.texture(SpinAttackType.FIRE.textureId());
        return original.call(object);
    }
}
