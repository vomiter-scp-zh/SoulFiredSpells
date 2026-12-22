package com.vomiter.soulfiredspells.config;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class SFSServerConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue CONSUME_CONVERTER_DURABILITY;
    public static final ModConfigSpec.BooleanValue CONVERT_SOUL_BLOCK;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> CONVERTABLE_FIRE_MAGIC;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST;

    static {
        var builder = new ModConfigSpec.Builder();
        CONSUME_CONVERTER_DURABILITY = builder
                .comment("Whether converting a fire spell consumes converter durability.")
                .define("consume_converter_durability", true);
        CONVERT_SOUL_BLOCK = builder
                .comment("Whether sorcery soul fire can convert tagged blocks below it.")
                .define("convert_soul_block", false);
        CONVERTABLE_FIRE_MAGIC = builder
                .comment("Spell IDs eligible for soul fire conversion. Durability is controlled by consume_converter_durability.")
                .defineListAllowEmpty("convertableFireMagic", List.of(
                        "irons_spellbooks:blaze_storm",
                        "irons_spellbooks:burning_dash",
                        "irons_spellbooks:fire_arrow",
                        "irons_spellbooks:fire_breath",
                        "irons_spellbooks:fireball",
                        "irons_spellbooks:firebolt",
                        "irons_spellbooks:flaming_barrage",
                        "irons_spellbooks:flaming_strike",
                        "irons_spellbooks:heat_surge",
                        "irons_spellbooks:magma_bomb",
                        "irons_spellbooks:raise_hell",
                        "irons_spellbooks:scorch",
                        "irons_spellbooks:wall_of_fire",
                        "gametechbcs_spellbooks:flames_reborn",
                        "apprenticecodex:catch_flame",
                        "apprenticecodex:combustion_jet",
                        "apprenticecodex:thermal_process",
                        "apprenticecodex:magic_spear",
                        "apprenticecodex:thermal_slice",
                        "gametechbcs_spellbooks:meteor_storm"
                ), () -> "irons_spellbooks:firebolt", SFSServerConfig::isSpellId);
        CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST = builder
                .comment("Spell IDs eligible for conversion without durability cost, even if absent from convertableFireMagic.")
                .defineListAllowEmpty("convertableFireMagicWithoutDurabilityCost",
                        List.of("gametechbcs_spellbooks:flames_reborn"),
                        () -> "gametechbcs_spellbooks:flames_reborn", SFSServerConfig::isSpellId);
        SPEC = builder.build();
    }

    private static boolean isSpellId(Object value) {
        return value instanceof String id && id.indexOf(':') >= 0 && ResourceLocation.tryParse(id) != null;
    }

    private SFSServerConfig() {}
}
