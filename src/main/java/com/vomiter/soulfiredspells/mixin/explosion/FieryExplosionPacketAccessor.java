package com.vomiter.soulfiredspells.mixin.explosion;

import io.redspace.ironsspellbooks.network.particles.FieryExplosionParticlesPacket;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(FieryExplosionParticlesPacket.class)
public interface FieryExplosionPacketAccessor {
    @Accessor(value = "pos1", remap = false) Vec3 sfs$position();
    @Accessor(value = "radius", remap = false) float sfs$radius();
}
