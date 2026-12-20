package com.vomiter.soulfiredspells.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    @WrapMethod(method = "addParticle(Lnet/minecraft/core/particles/ParticleOptions;ZDDDDDD)V")
    private void sfs$addParticles(ParticleOptions particleData, boolean forceAlwaysRender, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Operation<Void> original){
        original.call(
                SoulConversionHelpers.convertOrRemain(particleData),
                forceAlwaysRender,
                x, y, z,
                xSpeed, ySpeed, zSpeed
        );
    }

    @WrapMethod(
            method = "addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"
    )
    private void sfs$addParticle(
            ParticleOptions particleData,
            double x, double y, double z,
            double xSpeed, double ySpeed, double zSpeed,
            Operation<Void> original
    ) {
        original.call(
                SoulConversionHelpers.convertOrRemain(particleData),
                x, y, z,
                xSpeed, ySpeed, zSpeed
        );
    }

}
