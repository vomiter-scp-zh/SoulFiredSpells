package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class SFSBlockTags {
    public static final TagKey<Block> CONVERT_TO_SOUL_SAND = TagKey.create(
            Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "convert_to_soul_sand"));
    public static final TagKey<Block> CONVERT_TO_SOUL_SOIL = TagKey.create(
            Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "convert_to_soul_soil"));

    private SFSBlockTags() {}
}
