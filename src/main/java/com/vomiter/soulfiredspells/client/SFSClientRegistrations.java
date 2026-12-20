package com.vomiter.soulfiredspells.client;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = SoulFiredSpells.MODID, value = Dist.CLIENT)
public final class SFSClientRegistrations {
    private SFSClientRegistrations() {}

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ClientSoulRenderers.register(event);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        SFSParticleProviders.providers(event);
    }

    @SubscribeEvent
    public static void registerCurioRenderers(FMLClientSetupEvent event) {
        ClientSoulRenderers.registerCuriosRenderer(event);
    }
}
