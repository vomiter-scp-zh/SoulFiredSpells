package com.vomiter.soulfiredspells.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public final class SFSParticleDescriptions implements DataProvider {
    private final PackOutput.PathProvider paths;
    private final String name;
    private final Map<ResourceLocation, List<ResourceLocation>> descriptions;

    SFSParticleDescriptions(PackOutput output) {
        this(output, "SFS particle descriptions", Map.of(
                SFSParticles.DRAGON_FIRE.getId(), frames("dragon_fire_", 1, 8),
                SFSParticles.FIRE_EMITTER.getId(), frames("dragon_fire_", 1, 3),
                SFSParticles.EMBERS.getId(), frames("dragon_fire_", 4, 8),
                SFSParticles.FIERY_SMOKE.getId(), frames("fiery_smoke_", 0, 9),
                SFSParticles.FLAME_STRIKE.getId(), frames("flame_strike_", 1, 4),
                SFSParticles.FLAME.getId(), List.of(ResourceLocation.withDefaultNamespace("particle/flame")),
                SFSParticles.LAVA.getId(), List.of(ResourceLocation.withDefaultNamespace("particle/lava"))
        ));
    }

    public SFSParticleDescriptions(PackOutput output, String name,
                                   Map<ResourceLocation, List<ResourceLocation>> descriptions) {
        paths = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "particles");
        this.name = name;
        this.descriptions = descriptions;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return CompletableFuture.allOf(descriptions.entrySet().stream()
                .map(entry -> save(output, entry.getKey(), entry.getValue()))
                .toArray(CompletableFuture<?>[]::new));
    }

    private static List<ResourceLocation> frames(String prefix, int first, int last) {
        return IntStream.rangeClosed(first, last)
                .mapToObj(i -> ResourceLocation.fromNamespaceAndPath("irons_spellbooks", "particle/" + prefix + i))
                .toList();
    }

    private CompletableFuture<?> save(CachedOutput output, ResourceLocation particle, List<ResourceLocation> sprites) {
        // These sprites are created at runtime, so there are no PNGs for ParticleDescriptionProvider to validate.
        var textures = new JsonArray();
        for (var sprite : sprites) {
            textures.add(SoulFireTextures.spriteId(sprite).toString());
        }
        var json = new JsonObject();
        json.add("textures", textures);
        return DataProvider.saveStable(output, json, paths.json(particle));
    }

    @Override
    public String getName() {
        return name;
    }
}
