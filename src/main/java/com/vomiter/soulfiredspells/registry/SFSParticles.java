package com.vomiter.soulfiredspells.registry;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.client.texture.SoulFirePalette;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.particle.FlameStrikeParticleOptions;
import io.redspace.ironsspellbooks.particle.SparkParticleOptions;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import org.joml.Vector3f;
import io.redspace.ironsspellbooks.registries.ParticleRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class SFSParticles {
    private static final DeferredRegister<ParticleType<?>> TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, SoulFiredSpells.MODID);
    public static final RegistryObject<SimpleParticleType> DRAGON_FIRE = simple("soul_cast_dragon_fire");
    public static final RegistryObject<SimpleParticleType> FIRE_EMITTER = simple("soul_cast_fire_emitter");
    public static final RegistryObject<SimpleParticleType> EMBERS = simple("soul_cast_embers");
    public static final RegistryObject<SimpleParticleType> FIERY_SMOKE = simple("soul_cast_fiery_smoke");
    public static final RegistryObject<SimpleParticleType> FLAME = simple("soul_cast_flame");
    public static final RegistryObject<SimpleParticleType> LAVA = simple("soul_cast_lava");
    private static final ParticleOptions.Deserializer<FlameStrikeParticleOptions> SOUL_STRIKE_DESERIALIZER =
            new ParticleOptions.Deserializer<>() {
                @Override
                public FlameStrikeParticleOptions fromCommand(ParticleType<FlameStrikeParticleOptions> type,
                                                              StringReader reader) throws CommandSyntaxException {
                    return new SoulStrike(FlameStrikeParticleOptions.DESERIALIZER.fromCommand(type, reader));
                }

                @Override
                public FlameStrikeParticleOptions fromNetwork(ParticleType<FlameStrikeParticleOptions> type,
                                                              FriendlyByteBuf buf) {
                    return new SoulStrike(FlameStrikeParticleOptions.DESERIALIZER.fromNetwork(type, buf));
                }
            };

    public static final RegistryObject<ParticleType<FlameStrikeParticleOptions>> FLAME_STRIKE =
            TYPES.register("soul_cast_flame_strike", () -> new ParticleType<FlameStrikeParticleOptions>(false, SOUL_STRIKE_DESERIALIZER) {
                @Override
                public Codec<FlameStrikeParticleOptions> codec() {
                    return FlameStrikeParticleOptions.CODEC.xmap(SoulStrike::new, strike -> strike);
                }
            });

    private static RegistryObject<SimpleParticleType> simple(String id) {
        return TYPES.register(id, () -> new SimpleParticleType(false));
    }

    private SFSParticles() {
    }

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }

    public static ParticleType<?> convertSimpleType(ParticleType<?> type) {
        if (type == ParticleRegistry.DRAGON_FIRE_PARTICLE.get()) return DRAGON_FIRE.get();
        if (type == ParticleRegistry.FIRE_PARTICLE.get()) return FIRE_EMITTER.get();
        if (type == ParticleRegistry.EMBER_PARTICLE.get()) return EMBERS.get();
        if (type == ParticleRegistry.FIERY_SMOKE_PARTICLE.get()) return FIERY_SMOKE.get();
        if (type == ParticleTypes.FLAME) return FLAME.get();
        if (type == ParticleTypes.LAVA) return LAVA.get();
        return type;
    }

    public static ParticleOptions convert(ParticleOptions options) {
        if (options instanceof FlameStrikeParticleOptions strike && !(options instanceof SoulStrike)) {
            return new SoulStrike(strike);
        }
        if (options instanceof BlastwaveParticleOptions blast) {
            return new BlastwaveParticleOptions(mapColor(blast.getColor()), blast.getScale());
        }
        if (options == ParticleHelper.FIERY_SPARKS && options instanceof SparkParticleOptions spark) {
            return new SparkParticleOptions(mapColor(spark.getColor()));
        }
        if (options instanceof SimpleParticleType type && convertSimpleType(type) instanceof SimpleParticleType converted) {
            return converted;
        }
        return options;
    }

    private static Vector3f mapColor(Vector3f color) {
        int abgr = 0xFF000000 | Math.round(color.x * 255) | (Math.round(color.y * 255) << 8)
                | (Math.round(color.z * 255) << 16);
        int mapped = SoulFirePalette.recolorAbgr(abgr);
        return new Vector3f((mapped & 255) / 255f, ((mapped >>> 8) & 255) / 255f, ((mapped >>> 16) & 255) / 255f);
    }

    private static final class SoulStrike extends FlameStrikeParticleOptions {
        private SoulStrike(FlameStrikeParticleOptions original) {
            super(original.xf, original.yf, original.zf, original.mirror, original.vertical, original.scale);
        }

        @Override
        public ParticleType<FlameStrikeParticleOptions> getType() {
            return FLAME_STRIKE.get();
        }
    }
}
