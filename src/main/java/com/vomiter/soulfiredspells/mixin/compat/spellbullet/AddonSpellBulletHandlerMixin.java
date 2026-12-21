package com.vomiter.soulfiredspells.mixin.compat.spellbullet;

import com.ironsspellbullet.compat.addon.AddonSpellBulletHandler;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(AddonSpellBulletHandler.class)
public class AddonSpellBulletHandlerMixin {
    @WrapOperation(method = "handleImpact",
            slice = @Slice(from = @At(value = "INVOKE",
                    target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager;queueMeteorStormZone(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/phys/Vec3;FIIDLio/redspace/ironsspellbooks/api/spells/AbstractSpell;)V")),
            at = @At(value = "INVOKE", ordinal = 0,
                    target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"))
    private static int sfs$meteorImpactParticles(
            ServerLevel level, ParticleOptions type, double x, double y, double z, int count,
            double offsetX, double offsetY, double offsetZ, double speed, Operation<Integer> original) {
        return original.call(level, SoulConversionHelpers.convertOrRemain(type),
                x, y, z, count, offsetX, offsetY, offsetZ, speed);
    }
}
