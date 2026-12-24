package com.vomiter.soulfiredspells.config;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class SFSServerConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.DoubleValue SOUL_FIRE_DAMAGE_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue CONVERT_SOUL_BLOCK;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> CONVERTABLE_FIRE_MAGIC_BLACKLIST;

    static {
        var builder = new ModConfigSpec.Builder();
        SOUL_FIRE_DAMAGE_MULTIPLIER = builder
                .comment("Damage multiplier for converted fire spells and soul fire fields. Does not affect burning damage.")
                .defineInRange("soul_fire_damage_multiplier", 1.15D, 0.0D, Double.MAX_VALUE);
        CONVERT_SOUL_BLOCK = builder
                .comment("Whether sorcery soul fire can convert tagged blocks below it.")
                .define("convert_soul_block", false);
        CONVERTABLE_FIRE_MAGIC_BLACKLIST = builder
                .comment("Built-in spell IDs to exclude from soul fire conversion.")
                .defineListAllowEmpty("convertableFireMagicBlacklist", List.of(),
                        () -> "irons_spellbooks:firebolt", SFSServerConfig::isSpellId);
        SPEC = builder.build();
    }

    private static boolean isSpellId(Object value) {
        return value instanceof String id && id.indexOf(':') >= 0 && ResourceLocation.tryParse(id) != null;
    }

    private SFSServerConfig() {}
}
