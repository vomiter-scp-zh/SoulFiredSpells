package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = MagicManager.class, remap = false)
public class MagicManagerMixin {
    //This is helper method for send particles from serve to client.
    //For client-only particles, check ClientLevelMixin
    @WrapMethod(method = "spawnParticles")
    private static void sfs$spawnParticles(Level level, ParticleOptions particle, double x, double y, double z, int count, double deltaX, double deltaY, double deltaZ, double speed, boolean force, Operation<Void> original){
        original.call(
                level,
                SFSFlag.shouldConvert()? SFSParticles.convert(particle): particle,
                x, y, z,
                count,
                deltaX, deltaY, deltaZ,
                speed, force
        );
    }
}
