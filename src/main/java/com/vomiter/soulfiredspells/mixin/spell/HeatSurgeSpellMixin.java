package com.vomiter.soulfiredspells.mixin.spell;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.network.particles.ShockwaveParticlesPacket;
import io.redspace.ironsspellbooks.spells.fire.HeatSurgeSpell;
import it.crystalnest.soul_fire_d.api.FireManager;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HeatSurgeSpell.class)
public class HeatSurgeSpellMixin {
    @WrapOperation(method = "onCast", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/network/PacketDistributor;sendToPlayersTrackingEntityAndSelf(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;[Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;)V"))
    private void sfs$sendPacket(Entity entity, CustomPacketPayload payload, CustomPacketPayload[] payloads, Operation<Void> original, @Local(name = "radius") float radius){
        if (!SFSFlag.shouldConvert()) {
            original.call(entity, payload, payloads);
            return;
        }
        original.call(entity, new ShockwaveParticlesPacket(new Vec3(entity.getX(), entity.getY() + (double)0.165F, entity.getZ()), radius, SFSParticles.FIRE_EMITTER.get()), payloads);
    }

    @WrapOperation(method = "lambda$onCast$1", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setRemainingFireTicks(I)V"))
    private void sfs$setFire(LivingEntity instance, int i, Operation<Void> original){
        if (SFSFlag.shouldConvert()){
            FireManager.setOnFire(instance, (float) i / 20, FireManager.SOUL_FIRE_TYPE);
            return;
        }
        original.call(instance, i);

    }
}
