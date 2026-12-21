package com.vomiter.soulfiredspells.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SFSServerConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue CONSUME_CONVERTER_DURABILITY;
    public static final ModConfigSpec.BooleanValue CONVERT_SOUL_BLOCK;

    static {
        var builder = new ModConfigSpec.Builder();
        CONSUME_CONVERTER_DURABILITY = builder
                .comment("Whether converting a fire spell consumes converter durability.")
                .define("consume_converter_durability", true);
        CONVERT_SOUL_BLOCK = builder
                .comment("Whether sorcery soul fire can convert tagged blocks below it.")
                .define("convert_soul_block", false);
        SPEC = builder.build();
    }

    private SFSServerConfig() {}
}
