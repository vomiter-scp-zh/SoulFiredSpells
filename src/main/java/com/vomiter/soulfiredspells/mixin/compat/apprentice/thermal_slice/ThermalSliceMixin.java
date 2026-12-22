package com.vomiter.soulfiredspells.mixin.compat.apprentice.thermal_slice;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.apprentice.ApprenticeEntitySoulMarker;
import jp.aquafactory.apprenticecodex.spell.thermalslice.ThermalSliceKatanaEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThermalSliceKatanaEntity.class)
public abstract class ThermalSliceMixin extends Entity implements ApprenticeEntitySoulMarker {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(ThermalSliceKatanaEntity.class, EntityDataSerializers.BOOLEAN);

    public ThermalSliceMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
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

    @WrapMethod(method = "spawnRemovalLineParticle", remap = false)
    private void sfs$removalTrail(String bone, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call(bone);
        }
    }
}
