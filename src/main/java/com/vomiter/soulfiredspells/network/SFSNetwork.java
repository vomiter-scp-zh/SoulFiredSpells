package com.vomiter.soulfiredspells.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public class SFSNetwork {
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(SFSSoulExplosionPayload.TYPE, SFSSoulExplosionPayload.STREAM_CODEC, (payload, context) ->
                context.enqueueWork(() -> SFSSoulExplosionPayload.ClientHandler.run(payload)));
    }
}
