package com.vomiter.soulfiredspells.mixin.explosion;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.network.SFSSoulExplosionPayload;
import io.redspace.ironsspellbooks.network.particles.FieryExplosionParticlesPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(PacketDistributor.class)
public class PacketDistributorMixin {
    @WrapMethod(method = "sendToPlayersTrackingEntity")
    private static void sfs$sendPacket(Entity entity, CustomPacketPayload payload, CustomPacketPayload[] payloads, Operation<Void> original){
        if (SFSFlag.shouldConvert() && payload instanceof FieryExplosionPacketAccessor explosionParticlesPacket && payload.type().equals(FieryExplosionParticlesPacket.TYPE)){
            original.call(entity, new SFSSoulExplosionPayload(explosionParticlesPacket.sfs$position(), explosionParticlesPacket.sfs$radius()), payloads);
            return;
        }
        original.call(entity, payload, payloads);
    }
}
