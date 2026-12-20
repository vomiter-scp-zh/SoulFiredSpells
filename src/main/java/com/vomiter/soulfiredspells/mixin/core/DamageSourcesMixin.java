package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.common.conversion.ISpellDamageTypeWithFireType;
import io.redspace.ironsspellbooks.damage.DamageSources;
import it.crystalnest.prometheus.api.FireManager;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DamageSources.class)
public class DamageSourcesMixin {
    @WrapOperation(method = "postHitEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;igniteForTicks(I)V"))
    private static void sfs$igniteWithFireType(
            LivingEntity instance, int ticks, Operation<Void> original,
            @Local(name = "damageSource") DamageSource damageSource){
            if (damageSource instanceof ISpellDamageTypeWithFireType spellDamage){
                if (!spellDamage.sfs$getFireType().equals(FireManager.DEFAULT_FIRE_TYPE)){
                    FireManager.setOnFire(
                            instance,
                            (float) ticks / 20,
                            spellDamage.sfs$getFireType()
                    );
                }
            }
            original.call(instance, ticks);
    }
}
