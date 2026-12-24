package com.vomiter.soulfiredspells.mixin.compat.hazen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.entity.SoulFireField;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import io.redspace.ironsspellbooks.entity.spells.fiery_dagger.FieryDaggerEntity;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireField;
import net.hazen.hazennstuff.Entity.Spells.Fire.FireDaggers.FieryDaggerMagicProjectile;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FieryDaggerMagicProjectile.class, remap = false)
public abstract class FieryDaggerProjectileMixin extends FieryDaggerEntity implements ICompatEntitySoulMarker {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(FieryDaggerMagicProjectile.class, EntityDataSerializers.BOOLEAN);

    protected FieryDaggerProjectileMixin(EntityType<? extends Projectile> type, Level level) {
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

    @WrapMethod(method = "onHit")
    private void sfs$hit(HitResult hit, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call(hit);
        }
    }

    // Child daggers capture this same scope in their constructors.
    @WrapMethod(method = "createDaggerZone")
    private void sfs$daggerZone(Vec3 center, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call(center);
        }
    }

    @WrapMethod(method = "impactParticles")
    private void sfs$impactParticles(double x, double y, double z, Operation<Void> original) {
        try (var ignored = SFSFlag.enter(sfs$isSoul())) {
            original.call(x, y, z);
        }
    }

    @WrapOperation(method = "createFireField", at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/level/Level;)Lio/redspace/ironsspellbooks/entity/spells/magma_ball/FireField;"))
    private FireField sfs$field(Level level, Operation<FireField> original) {
        return sfs$isSoul() ? new SoulFireField(SFSEntities.SOUL_FIRE_FIELD.get(), level) : original.call(level);
    }
}
