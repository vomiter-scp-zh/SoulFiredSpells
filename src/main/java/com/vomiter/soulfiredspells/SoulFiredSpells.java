package com.vomiter.soulfiredspells;

import com.mojang.logging.LogUtils;
import com.vomiter.soulfiredspells.command.SFSDevCommands;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.compat.hazen.HazenCompat;
import com.vomiter.soulfiredspells.config.SFSClientConfig;
import com.vomiter.soulfiredspells.config.SFSServerConfig;
import com.vomiter.soulfiredspells.data.SFSData;
import com.vomiter.soulfiredspells.registry.SFSRegistries;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(SoulFiredSpells.MODID)
public final class SoulFiredSpells {
    public static final String MODID = "soulfiredspells";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SoulFiredSpells(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        context.registerConfig(ModConfig.Type.SERVER, SFSServerConfig.SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, SFSClientConfig.SPEC);
        SFSRegistries.register(modBus);
        HazenCompat.init(modBus);
        modBus.addListener(SFSData::gather);
        MinecraftForge.EVENT_BUS.addListener(SoulConversionHelpers::onChangeCurios);
        MinecraftForge.EVENT_BUS.addListener(SoulConversionHelpers::onSoulSpellDamage);
        MinecraftForge.EVENT_BUS.addListener(SoulConversionHelpers::onEntityLeaveLevel);
        if (!FMLEnvironment.production) {
            MinecraftForge.EVENT_BUS.addListener(SFSDevCommands::register);
        }
    }
}
