package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.network.SFSNetwork;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

public final class SFSRegistries {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, SoulFiredSpells.MODID);

    public static final Supplier<AttachmentType<Map<UUID, Entity>>> CONVERTED_ENTITIES =
            ATTACHMENTS.register("converted_entities", () -> AttachmentType.<Map<UUID, Entity>>builder(() -> new HashMap<>()).build());

    private SFSRegistries() {}

    public static void register(IEventBus bus) {
        ATTACHMENTS.register(bus);
        SFSBlocks.register(bus);
        SFSItems.register(bus);
        SFSCreativeTabs.register(bus);
        SFSRecipeSerializers.register(bus);
        SFSEntities.register(bus);
        SFSParticles.register(bus);
        bus.addListener(SFSNetwork::register);
    }
}
