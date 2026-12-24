package com.vomiter.soulfiredspells.compat.hazen;

import com.mojang.serialization.MapCodec;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.hazen.hazennstuff.Particle.SlashParticles.Spells.ScorchingSlash.ScorchingSlashOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class HazenRegistries {
    private static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, SoulFiredSpells.MODID);

    public static final DeferredHolder<ParticleType<?>, ParticleType<ScorchingSlashOptions>> SOUL_SCORCHING_SLASH =
            PARTICLES.register("soul_hazen_scorching_slash", () -> new ParticleType<>(false) {
                @Override
                public MapCodec<ScorchingSlashOptions> codec() {
                    return ScorchingSlashOptions.MAP_CODEC.xmap(SoulSlash::new, slash -> slash);
                }

                @Override
                public StreamCodec<? super RegistryFriendlyByteBuf, ScorchingSlashOptions> streamCodec() {
                    return ScorchingSlashOptions.STREAM_CODEC.map(SoulSlash::new, slash -> slash);
                }
            });

    public static void register(IEventBus bus) {
        PARTICLES.register(bus);
    }

    public static class SoulSlash extends ScorchingSlashOptions {
        public SoulSlash(ScorchingSlashOptions source) {
            super(source.xf, source.yf, source.zf, source.mirror, source.vertical, source.scale);
        }

        @Override
        public ParticleType<ScorchingSlashOptions> getType() {
            return SOUL_SCORCHING_SLASH.get();
        }
    }

    private HazenRegistries() {}
}
