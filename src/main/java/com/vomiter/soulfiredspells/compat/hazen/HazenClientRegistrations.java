package com.vomiter.soulfiredspells.compat.hazen;

import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import net.hazen.hazennstuff.Particle.SlashParticles.Spells.ScorchingSlash.ScorchingSlash;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

final class HazenClientRegistrations {
    static void register(IEventBus bus) {
        SoulFireTextures.PARTICLE_SPRITES.addAll(HazenCompat.PARTICLE_SPRITES);
        bus.addListener(HazenClientRegistrations::particles);
    }

    private static void particles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(HazenRegistries.SOUL_SCORCHING_SLASH.get(), ScorchingSlash.Provider::new);
    }
}
