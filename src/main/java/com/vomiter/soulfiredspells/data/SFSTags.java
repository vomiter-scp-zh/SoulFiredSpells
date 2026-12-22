package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.registry.SFSBlockTags;
import com.vomiter.soulfiredspells.registry.SFSBlocks;
import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

final class SFSTags {
    private SFSTags() {}

    static final class BlockProvider extends BlockTagsProvider {
        BlockProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
            super(output, lookup, SoulFiredSpells.MODID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider lookup) {
            tag(BlockTags.FIRE).add(SFSBlocks.SORCERY_SOUL_FIRE.get());
            tag(SFSBlockTags.CONVERT_TO_SOUL_SAND).add(Blocks.SAND);
            tag(SFSBlockTags.CONVERT_TO_SOUL_SOIL).add(Blocks.DIRT);
        }
    }

    static final class Items extends ItemTagsProvider {
        Items(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
              CompletableFuture<TagLookup<Block>> blocks, ExistingFileHelper files) {
            super(output, lookup, blocks, SoulFiredSpells.MODID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider lookup) {
            tag(SoulConversionHelpers.SOUL_FLAME_CONVERTER)
                    .add(SFSItems.SOUL_FLAME_NECKLACE.get(), SFSItems.SOUL_FLAME_RING.get());
            tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "necklace")))
                    .add(SFSItems.SOUL_FLAME_NECKLACE.get());
            tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", "ring")))
                    .add(SFSItems.SOUL_FLAME_RING.get());
        }
    }
}
