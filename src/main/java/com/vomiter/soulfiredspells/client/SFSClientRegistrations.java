package com.vomiter.soulfiredspells.client;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = SoulFiredSpells.MODID, value = Dist.CLIENT)
public final class SFSClientRegistrations {
    public static final ModelResourceLocation SOUL_FIRE_SCROLL_MODEL = ModelResourceLocation.standalone(
            ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "item/scroll_soul_fire"));

    private SFSClientRegistrations() {}

    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(SOUL_FIRE_SCROLL_MODEL);
    }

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
