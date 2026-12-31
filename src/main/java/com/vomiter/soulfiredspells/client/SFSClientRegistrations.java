package com.vomiter.soulfiredspells.client;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = SoulFiredSpells.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class SFSClientRegistrations {
    public static final ResourceLocation SOUL_FIRE_SCROLL_MODEL =
            ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "item/scroll_soul_fire");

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
