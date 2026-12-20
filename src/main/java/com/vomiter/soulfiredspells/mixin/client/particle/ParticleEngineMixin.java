package com.vomiter.soulfiredspells.mixin.client.particle;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.client.SFSParticleProviders;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @WrapMethod(method = "makeParticle")
    private Particle sfs$makeParticle(ParticleOptions particleData, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Operation<Particle> original){
        var particle = original.call(particleData, x, y, z, xSpeed, ySpeed, zSpeed);
        var id = BuiltInRegistries.PARTICLE_TYPE.getKey(particleData.getType());
        if (id.getNamespace().equals(SoulFiredSpells.MODID) && id.getPath().startsWith("soul_")){
            ((SFSParticleProviders.ISoulParticleMarker)particle).sfs$markSoul();
        }
        return particle;
    }

    @WrapMethod(method = "tickParticle(Lnet/minecraft/client/particle/Particle;)V")
    private void sfs$tickParticle(Particle particle, Operation<Void> original){
        try (var ignored = SFSFlag.enter(((SFSParticleProviders.ISoulParticleMarker)particle).sfs$getMark())){
            original.call(particle);
        }
    }
}
