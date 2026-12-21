package com.vomiter.soulfiredspells.mixin.compat.gtbc;

import com.gametechbc.gametechbcsspellbooks.effects.FlamesReborn.FlamesRebornEffect;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FlamesRebornEffect.class)
public class FlamesRebornEffectMixin {
    @WrapMethod(method = "applyEffectTick")
    private boolean sfs$applyEffect(LivingEntity entity, int amplifier, Operation<Boolean> original){
        try(var ignore = SFSFlag.enter(SoulConversionHelpers.findSoulFlameConverter(entity).isPresent())){
            return original.call(entity, amplifier);
        }
    }
    @WrapMethod(method = "onEffectRemoved")
    private void sfs$removed(LivingEntity entity, int amplifier, Operation<Boolean> original){
        try(var ignore = SFSFlag.enter(SoulConversionHelpers.findSoulFlameConverter(entity).isPresent())){
            original.call(entity, amplifier);
        }
    }

}
