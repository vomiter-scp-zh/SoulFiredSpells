package com.vomiter.soulfiredspells.compat.hazen;

import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.data.SFSParticleDescriptions;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public final class HazenCompat {
    static final List<String> PARTICLE_SPRITES = IntStream.range(0, 8)
            .mapToObj(i -> "hazennstuff:particle/scorching_slash_" + i).toList();

    private HazenCompat() {}

    public static void init(IEventBus bus) {
        if (!ModList.get().isLoaded("hazennstuff")) return;

        HazenRegistries.register(bus);
        SoulConversionHelpers.addConvertibleSpells(
                "hazennstuff:cinderous_step",
                "hazennstuff:fiery_dagger",
                "hazennstuff:scorching_slash"
        );
        bus.addListener(HazenCompat::gatherData);
        if (FMLEnvironment.dist.isClient()) {
            HazenClientRegistrations.register(bus);
        }
    }

    private static void gatherData(GatherDataEvent event) {
        if (event.includeClient()) {
            var sprites = PARTICLE_SPRITES.stream().map(ResourceLocation::parse).toList();
            var descriptions = Map.of(HazenRegistries.SOUL_SCORCHING_SLASH.getId(), sprites);
            event.getGenerator().addProvider(true, new SFSParticleDescriptions(
                    event.getGenerator().getPackOutput(), "SFS Hazen particle descriptions", descriptions));
        }
    }
}
