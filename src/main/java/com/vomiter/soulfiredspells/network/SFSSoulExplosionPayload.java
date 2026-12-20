package com.vomiter.soulfiredspells.network;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.player.ClientSpellCastHelper;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;

public record SFSSoulExplosionPayload(Vec3 position, float radius) implements CustomPacketPayload {
    static final Type<SFSSoulExplosionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "soul_fiery_explosion"));
    static final StreamCodec<RegistryFriendlyByteBuf, SFSSoulExplosionPayload> STREAM_CODEC =
            StreamCodec.of((buf, value) -> {
                buf.writeVec3(value.position);
                buf.writeFloat(value.radius);
            }, buf -> new SFSSoulExplosionPayload(buf.readVec3(), buf.readFloat()));

    @Override
    public Type<SFSSoulExplosionPayload> type() {
        return TYPE;
    }

    static final class ClientHandler {
        static void run(SFSSoulExplosionPayload payload) {
            try(var ignore = SFSFlag.enter(true)) {
                SoulFiredSpells.LOGGER.info("received explosion packet");
                ClientSpellCastHelper.handleClientboundFieryExplosion(payload.position, payload.radius);
            }
        }
    }
}
