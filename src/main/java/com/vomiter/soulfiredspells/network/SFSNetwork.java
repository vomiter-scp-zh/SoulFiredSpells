package com.vomiter.soulfiredspells.network;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class SFSNetwork {
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SoulFiredSpells.MODID, "soul_fiery_explosion"),
            () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);

    public static void register(FMLCommonSetupEvent event) {
        CHANNEL.messageBuilder(SFSSoulExplosionPayload.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(SFSSoulExplosionPayload::encode)
                .decoder(SFSSoulExplosionPayload::decode)
                .consumerMainThread((payload, context) -> SFSSoulExplosionPayload.ClientHandler.run(payload))
                .add();
    }

    public static void sendToPlayersTrackingEntity(Entity entity, SFSSoulExplosionPayload payload) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), payload);
    }
}
