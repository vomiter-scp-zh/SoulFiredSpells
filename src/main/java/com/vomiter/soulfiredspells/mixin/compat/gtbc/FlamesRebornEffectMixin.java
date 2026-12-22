package com.vomiter.soulfiredspells.mixin.compat.gtbc;

import com.gametechbc.gametechbcsspellbooks.effects.FlamesReborn.FlamesRebornEffect;
import com.gametechbc.gametechbcsspellbooks.init.GSSpells;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(FlamesRebornEffect.class)
public class FlamesRebornEffectMixin {
    @Unique
    private static boolean sfs$shouldConvertFlamesReborn(LivingEntity entity) {
        return SoulConversionHelpers.canConvertFireMagic(GSSpells.FLAMES_REBORN_SPELL.get())
                && SoulConversionHelpers.findSoulFlameConverter(entity).isPresent();
    }

    @WrapMethod(method = "applyEffectTick")
    private boolean sfs$applyEffect(LivingEntity entity, int amplifier, Operation<Boolean> original){
        try (var ignored = SFSFlag.enter(sfs$shouldConvertFlamesReborn(entity))) {
            return original.call(entity, amplifier);
        }
    }
    @WrapMethod(method = "onEffectRemoved")
    private void sfs$removed(LivingEntity entity, int amplifier, Operation<Boolean> original){
        try (var ignored = SFSFlag.enter(sfs$shouldConvertFlamesReborn(entity))) {
            original.call(entity, amplifier);
        }
    }

}
