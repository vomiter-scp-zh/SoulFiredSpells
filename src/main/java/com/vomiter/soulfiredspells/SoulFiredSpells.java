package com.vomiter.soulfiredspells;

import com.mojang.logging.LogUtils;
import com.vomiter.soulfiredspells.command.SFSDevCommands;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.compat.hazen.HazenCompat;
import com.vomiter.soulfiredspells.config.SFSClientConfig;
import com.vomiter.soulfiredspells.config.SFSServerConfig;
import com.vomiter.soulfiredspells.data.SFSData;
import com.vomiter.soulfiredspells.registry.SFSRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(SoulFiredSpells.MODID)
public final class SoulFiredSpells {
    public static final String MODID = "soulfiredspells";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SoulFiredSpells(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.SERVER, SFSServerConfig.SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, SFSClientConfig.SPEC);
        SFSRegistries.register(modBus);
        HazenCompat.init(modBus);
        modBus.addListener(SFSData::gather);
        NeoForge.EVENT_BUS.addListener(SoulConversionHelpers::onChangeCurios);
        NeoForge.EVENT_BUS.addListener(SoulConversionHelpers::onSoulSpellDamage);
        NeoForge.EVENT_BUS.addListener(SoulConversionHelpers::onEntityLeaveLevel);
        if (!FMLEnvironment.production) {
            NeoForge.EVENT_BUS.addListener(SFSDevCommands::register);
        }
    }
}
