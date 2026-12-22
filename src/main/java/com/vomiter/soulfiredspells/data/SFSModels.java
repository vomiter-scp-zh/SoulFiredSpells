package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.registry.SFSBlocks;
import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

final class SFSModels extends BlockStateProvider {
    SFSModels(PackOutput output, ExistingFileHelper files) {
        super(output, SoulFiredSpells.MODID, files);
    }

    @Override
    protected void registerStatesAndModels() {
        var fire = getMultipartBuilder(SFSBlocks.SORCERY_SOUL_FIRE.get());
        fire.part()
                .modelFile(fireModel("floor0")).nextModel()
                .modelFile(fireModel("floor1")).addModel();

        var side0 = fireModel("side0");
        var side1 = fireModel("side1");
        var alt0 = fireModel("side_alt0");
        var alt1 = fireModel("side_alt1");
        for (int rotation = 0; rotation < 360; rotation += 90) {
            fire.part()
                    .modelFile(side0).rotationY(rotation).nextModel()
                    .modelFile(side1).rotationY(rotation).nextModel()
                    .modelFile(alt0).rotationY(rotation).nextModel()
                    .modelFile(alt1).rotationY(rotation).addModel();
        }

        itemModels().basicItem(SFSItems.EMPTY_SOUL_FLAME_AMBER.get());
        itemModels().basicItem(SFSItems.SOUL_FLAME_AMBER.get());
        itemModels().basicItem(SFSItems.SOUL_FLAME_NECKLACE.get());
        itemModels().basicItem(SFSItems.SOUL_FLAME_RING.get());
    }

    private ModelFile fireModel(String variant) {
        String name = "soul_fire_" + variant;
        return models().withExistingParent(name, ResourceLocation.withDefaultNamespace("block/" + name))
                .renderType(ResourceLocation.withDefaultNamespace("cutout"));
    }
}
