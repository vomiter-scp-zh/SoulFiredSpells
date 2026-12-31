package com.vomiter.soulfiredspells.network;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.player.ClientSpellCastHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;

public record SFSSoulExplosionPayload(Vec3 position, float radius) {
    void encode(FriendlyByteBuf buf) {
        buf.writeDouble(position.x);
        buf.writeDouble(position.y);
        buf.writeDouble(position.z);
        buf.writeFloat(radius);
    }

    static SFSSoulExplosionPayload decode(FriendlyByteBuf buf) {
        return new SFSSoulExplosionPayload(
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()), buf.readFloat());
    }

    static final class ClientHandler {
        static void run(SFSSoulExplosionPayload payload) {
            try (var ignore = SFSFlag.enter(true)) {
                ClientSpellCastHelper.handleClientboundFieryExplosion(payload.position, payload.radius);
            }
        }
    }
}
