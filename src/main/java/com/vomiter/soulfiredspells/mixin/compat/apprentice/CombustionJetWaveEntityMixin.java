package com.vomiter.soulfiredspells.mixin.compat.apprentice;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import jp.aquafactory.apprenticecodex.spell.combustionjet.CombustionJetWaveEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CombustionJetWaveEntity.class)
public abstract class CombustionJetWaveEntityMixin extends Entity {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(CombustionJetWaveEntity.class, EntityDataSerializers.BOOLEAN);

    protected CombustionJetWaveEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sfs$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SFS_SOUL, false);
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V", at = @At("RETURN"))
    private void sfs$mark(EntityType<?> type, Level level, CallbackInfo ci) {
        if (!level.isClientSide && SFSFlag.shouldConvert()) {
            getEntityData().set(SFS_SOUL, true);
        }
    }

    @WrapOperation(method = "affectEntity", remap = false, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;setRemainingFireTicks(I)V"))
    private void sfs$ignite(LivingEntity target, int ticks, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(getEntityData().get(SFS_SOUL))) {
            original.call(target, ticks);
        }
    }

    @WrapMethod(method = "spawnTrailParticles", remap = false)
    private void sfs$colorTrail(Vec3 movement, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(getEntityData().get(SFS_SOUL))) {
            original.call(movement);
        }
    }
}
