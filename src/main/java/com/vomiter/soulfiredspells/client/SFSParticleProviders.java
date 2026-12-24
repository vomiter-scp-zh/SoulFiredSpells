package com.vomiter.soulfiredspells.client;

import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.particle.*;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.LavaParticle;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

public class SFSParticleProviders {
    public static void providers(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(SFSParticles.DRAGON_FIRE.get(), DragonFireParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.FIRE_EMITTER.get(), FireParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.EMBERS.get(), EmberParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.FIERY_SMOKE.get(), FierySmokeParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.FLAME_STRIKE.get(), FlameStrikeParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(SFSParticles.LAVA.get(), LavaParticle.Provider::new);
    }

    public interface ISoulParticleMarker {
        void sfs$markSoul();
        boolean sfs$getMark();
    }
}
