package com.vomiter.soulfiredspells.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class SFSClientConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue RECOLOR_SPELL_ICONS;
    public static final ForgeConfigSpec.BooleanValue RECOLOR_SPELL_SCROLLS;

    static {
        var builder = new ForgeConfigSpec.Builder();
        RECOLOR_SPELL_ICONS = builder
                .comment("Whether equipped soul flame converters recolor convertible spell icons.")
                .define("recolorSpellIcons", true);
        RECOLOR_SPELL_SCROLLS = builder
                .comment("Whether equipped soul flame converters recolor convertible spell scrolls.")
                .define("recolorSpellScrolls", true);
        SPEC = builder.build();
    }

    private SFSClientConfig() {}
}
