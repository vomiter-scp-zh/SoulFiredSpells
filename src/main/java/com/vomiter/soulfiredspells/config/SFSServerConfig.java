package com.vomiter.soulfiredspells.config;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class SFSServerConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue CONSUME_CONVERTER_DURABILITY;
    public static final ModConfigSpec.BooleanValue CONVERT_SOUL_BLOCK;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> CONVERTABLE_FIRE_MAGIC_BLACKLIST;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST_WHITELIST;

    static {
        var builder = new ModConfigSpec.Builder();
        CONSUME_CONVERTER_DURABILITY = builder
                .comment("Whether converting a fire spell consumes converter durability.")
                .define("consume_converter_durability", true);
        CONVERT_SOUL_BLOCK = builder
                .comment("Whether sorcery soul fire can convert tagged blocks below it.")
                .define("convert_soul_block", false);
        CONVERTABLE_FIRE_MAGIC_BLACKLIST = builder
                .comment("Built-in spell IDs to exclude from soul fire conversion. Takes precedence over the durability whitelist.")
                .defineListAllowEmpty("convertableFireMagicBlacklist", List.of(),
                        () -> "irons_spellbooks:firebolt", SFSServerConfig::isSpellId);
        CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST_WHITELIST = builder
                .comment("Additional eligible spells that can convert without consuming durability. Does not enable conversion.")
                .defineListAllowEmpty("convertableFireMagicWithoutDurabilityCostWhitelist", List.of(),
                        () -> "irons_spellbooks:firebolt", SFSServerConfig::isSpellId);
        SPEC = builder.build();
    }

    private static boolean isSpellId(Object value) {
        return value instanceof String id && id.indexOf(':') >= 0 && ResourceLocation.tryParse(id) != null;
    }

    private SFSServerConfig() {}
}
