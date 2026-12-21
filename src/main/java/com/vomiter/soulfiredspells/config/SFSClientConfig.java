package com.vomiter.soulfiredspells.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SFSClientConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue RECOLOR_SPELL_ICONS;

    static {
        var builder = new ModConfigSpec.Builder();
        RECOLOR_SPELL_ICONS = builder
                .comment("Whether equipped soul flame converters recolor fire spell icons.")
                .define("recolor_spell_icons", true);
        SPEC = builder.build();
    }

    private SFSClientConfig() {}
}
