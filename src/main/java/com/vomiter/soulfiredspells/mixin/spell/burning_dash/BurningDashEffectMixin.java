package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.effect.BurningDashEffect;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BurningDashEffect.class)
public class BurningDashEffectMixin {
    @WrapMethod(method = "applyEffectTick")
    private boolean sfs$applyEffect(LivingEntity livingEntity, int amplifier, Operation<Boolean> original){
        try(var ignored = SFSFlag.enter(SoulConversionHelpers.findSoulFlameConverter(livingEntity).isPresent())) {
            return original.call(livingEntity, amplifier);
        }
    }
}
