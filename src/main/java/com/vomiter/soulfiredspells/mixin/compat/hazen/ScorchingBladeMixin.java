package com.vomiter.soulfiredspells.mixin.compat.hazen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import net.hazen.hazennstuff.Entity.Spells.Fire.ScorchingSlash.ScorchingBlade;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ScorchingBlade.class, remap = false)
public abstract class ScorchingBladeMixin extends AbstractMagicProjectile implements ICompatEntitySoulMarker {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(ScorchingBlade.class, EntityDataSerializers.BOOLEAN);

    protected ScorchingBladeMixin(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SFS_SOUL, false);
    }

    @Override
    public void sfs$setSoul(boolean soul) {
        getEntityData().set(SFS_SOUL, soul);
    }

    @Override
    public boolean sfs$isSoul() {
        return getEntityData().get(SFS_SOUL);
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V", at = @At("RETURN"))
    private void sfs$captureSoul(EntityType<? extends Projectile> type, Level level, CallbackInfo ci) {
        if (!level.isClientSide()) sfs$setSoul(SFSFlag.shouldConvert());
    }

    @WrapMethod(method = "tick")
    private void sfs$tick(Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call();
        }
    }

    @WrapMethod(method = "impactParticles")
    private void sfs$impactParticles(double x, double y, double z, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call(x, y, z);
        }
    }
}
