package com.vomiter.soulfiredspells.mixin.compat.apprentice;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.apprentice.ApprenticeEntitySoulMarker;
import jp.aquafactory.apprenticecodex.spell.thermalprocess.ThermalProcessThrowerEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThermalProcessThrowerEntity.class)
public abstract class ThermalProcessThrowerMixin extends Entity implements ApprenticeEntitySoulMarker {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(ThermalProcessThrowerEntity.class, EntityDataSerializers.BOOLEAN);

    protected ThermalProcessThrowerMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    public void sfs$setSoul(boolean b) {
        getEntityData().set(SFS_SOUL, b);
    }

    public boolean sfs$isSoul() {
        return getEntityData().get(SFS_SOUL);
    }


    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sfs$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SFS_SOUL, false);
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)V", at = @At("RETURN"))
    private void sfs$mark(EntityType<?> type, Level level, LivingEntity owner, CallbackInfo ci) {
        sfs$setSoul(SFSFlag.shouldConvert());
    }

    @WrapOperation(method = "applyOrUpdateThermalProcessing", remap = false,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;igniteForSeconds(F)V", remap = true))
    private void sfs$ignite(LivingEntity target, float seconds, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(getEntityData().get(SFS_SOUL))) {
            original.call(target, seconds);
        }
    }

    @WrapMethod(method = "spawnBeamParticlesClient", remap = false)
    private void sfs$beamParticles(Level level, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(getEntityData().get(SFS_SOUL))) {
            original.call(level);
        }
    }
}
