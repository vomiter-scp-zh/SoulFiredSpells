package com.vomiter.soulfiredspells.mixin.compat;

import com.ironsspellbullet.spell.InstantBeamHandler;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.entity.spells.AbstractConeProjectile;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(InstantBeamHandler.class)
public class InstantBeanHandlerMixin {
    @WrapMethod(method = "configureAndSpawnCone")
    private static void sfs$fireBreath(ServerLevel level, LivingEntity shooter, Vec3 origin, Vec3 direction, AbstractSpell spell, float damage, AbstractConeProjectile cone, ParticleOptions primaryParticle, ParticleOptions secondaryParticle, Operation<Void> original){
        original.call(level, shooter, origin, direction, spell, damage, (AbstractConeProjectile)SoulConversionHelpers.convertOrRemain(cone), primaryParticle, secondaryParticle);
    }
}
