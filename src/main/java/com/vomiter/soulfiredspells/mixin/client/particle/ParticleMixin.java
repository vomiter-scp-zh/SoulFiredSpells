package com.vomiter.soulfiredspells.mixin.client.particle;

import com.vomiter.soulfiredspells.client.SFSParticleProviders;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Particle.class)
public class ParticleMixin implements SFSParticleProviders.ISoulParticleMarker {

    @Unique boolean sfs$isSoul = false;

    @Override
    public void sfs$markSoul() {
        sfs$isSoul = true;
    }

    @Override
    public boolean sfs$getMark() {
        return sfs$isSoul;
    }
}
