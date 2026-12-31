package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.network.SFSNetwork;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SFSRegistries {
    public static final Capability<ConvertedEntities> CONVERTED_ENTITIES =
            CapabilityManager.get(new CapabilityToken<>() {});

    private SFSRegistries() {}

    public static void register(IEventBus bus) {
        bus.addListener(SFSRegistries::registerCapabilities);
        MinecraftForge.EVENT_BUS.addGenericListener(Level.class, SFSRegistries::attachCapabilities);
        SFSBlocks.register(bus);
        SFSItems.register(bus);
        SFSCreativeTabs.register(bus);
        SFSRecipeSerializers.register(bus);
        SFSEntities.register(bus);
        SFSParticles.register(bus);
        SFSLootModifiers.register(bus);
        bus.addListener(SFSNetwork::register);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.register(ConvertedEntities.class);
    }

    private static void attachCapabilities(AttachCapabilitiesEvent<Level> event) {
        if (!(event.getObject() instanceof ServerLevel)) {
            return;
        }

        LazyOptional<ConvertedEntities> convertedEntities = LazyOptional.of(ConvertedEntities::new);
        event.addCapability(new ResourceLocation(SoulFiredSpells.MODID, "converted_entities"), new ICapabilityProvider() {
            @Override
            public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction side) {
                return CONVERTED_ENTITIES.orEmpty(capability, convertedEntities);
            }
        });
        event.addListener(convertedEntities::invalidate);
    }

    public static final class ConvertedEntities {
        private final Map<UUID, Entity> entities = new HashMap<>();

        public Map<UUID, Entity> entities() {
            return entities;
        }
    }
}
