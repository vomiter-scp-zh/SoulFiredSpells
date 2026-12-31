package com.vomiter.soulfiredspells.mixin.explosion;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.network.SFSNetwork;
import com.vomiter.soulfiredspells.network.SFSSoulExplosionPayload;
import io.redspace.ironsspellbooks.network.particles.FieryExplosionParticlesPacket;
import io.redspace.ironsspellbooks.setup.PacketDistributor;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = PacketDistributor.class, remap = false)
public class PacketDistributorMixin {
    @WrapMethod(method = "sendToPlayersTrackingEntity")
    private static void sfs$sendPacket(Entity entity, Object payload, Operation<Void> original) {
        if (SFSFlag.shouldConvert() && payload instanceof FieryExplosionParticlesPacket
                && payload instanceof FieryExplosionPacketAccessor explosionParticlesPacket) {
            SFSNetwork.sendToPlayersTrackingEntity(entity, new SFSSoulExplosionPayload(
                    explosionParticlesPacket.sfs$position(), explosionParticlesPacket.sfs$radius()));
            return;
        }
        original.call(entity, payload);
    }
}
