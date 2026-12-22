package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class SFSData {
    private SFSData() {}

    public static void gather(GatherDataEvent event) {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();
        var lookup = event.getLookupProvider();
        var existingFiles = event.getExistingFileHelper();

        if (event.includeServer()) {
            generator.addProvider(true, new SFSRecipes(output, lookup));
            generator.addProvider(true, new SFSLoot.AmberTable(output, lookup));
            generator.addProvider(true, new SFSLoot.AmberModifiers(output, lookup));

            var blocks = new SFSTags.BlockProvider(output, lookup, existingFiles);
            generator.addProvider(true, blocks);
            generator.addProvider(true, new SFSTags.Items(output, lookup, blocks.contentsGetter(), existingFiles));
        }

        if (event.includeClient()) {
            generator.addProvider(true, new SFSModels(output, existingFiles));
            generator.addProvider(true, new SFSLanguage(output, "en_us"));
            generator.addProvider(true, new SFSLanguage(output, "zh_tw"));
            generator.addProvider(true, new SFSParticleDescriptions(output));
        }
    }

    static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, path);
    }
}
