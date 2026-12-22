package com.vomiter.soulfiredspells.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SFSClientConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue RECOLOR_SPELL_ICONS;
    public static final ModConfigSpec.BooleanValue RECOLOR_FIRE_SCROLLS;

    static {
        var builder = new ModConfigSpec.Builder();
        RECOLOR_SPELL_ICONS = builder
                .comment("Whether equipped soul flame converters recolor fire spell icons.")
                .define("recolor_spell_icons", true);
        RECOLOR_FIRE_SCROLLS = builder
                .comment("Whether equipped soul flame converters recolor convertible spell scrolls.")
                .define("recolor_fire_scrolls", true);
        SPEC = builder.build();
    }

    private SFSClientConfig() {}
}
