package com.vomiter.soulfiredspells.mixin.spell;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.network.particles.ShockwaveParticlesPacket;
import io.redspace.ironsspellbooks.spells.fire.HeatSurgeSpell;
import it.crystalnest.soul_fire_d.api.FireManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = HeatSurgeSpell.class, remap = false)
public class HeatSurgeSpellMixin {
    @WrapOperation(method = "onCast", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/setup/PacketDistributor;sendToPlayersTrackingEntityAndSelf(Lnet/minecraft/world/entity/Entity;Ljava/lang/Object;)V"))
    private void sfs$sendPacket(Entity entity, Object message, Operation<Void> original, @Local(name = "radius") float radius){
        if (!SFSFlag.shouldConvert()) {
            original.call(entity, message);
            return;
        }
        original.call(entity, new ShockwaveParticlesPacket(new Vec3(entity.getX(), entity.getY() + (double)0.165F, entity.getZ()), radius, SFSParticles.FIRE_EMITTER.get()));
    }

    @WrapOperation(method = "lambda$onCast$1", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setRemainingFireTicks(I)V", remap = true))
    private void sfs$setFire(LivingEntity instance, int i, Operation<Void> original){
        if (SFSFlag.shouldConvert()){
            FireManager.setOnFire(instance, i / 20, FireManager.SOUL_FIRE_TYPE);
            return;
        }
        original.call(instance, i);

    }
}
