package com.vomiter.soulfiredspells;

import com.mojang.logging.LogUtils;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.registry.SFSRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(SoulFiredSpells.MODID)
public final class SoulFiredSpells {
    public static final String MODID = "soulfiredspells";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SoulFiredSpells(IEventBus modBus) {
        SFSRegistries.register(modBus);
        NeoForge.EVENT_BUS.addListener(SoulConversionHelpers::onChangeCurios);
    }
}
