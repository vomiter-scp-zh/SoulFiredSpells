package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.network.SFSNetwork;
import net.neoforged.bus.api.IEventBus;

public final class SFSRegistries {
    private SFSRegistries() {}

    public static void register(IEventBus bus) {
        SFSBlocks.register(bus);
        SFSItems.register(bus);
        SFSRecipeSerializers.register(bus);
        SFSEntities.register(bus);
        SFSParticles.register(bus);
        bus.addListener(SFSNetwork::register);
    }
}
