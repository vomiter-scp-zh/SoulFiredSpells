package com.vomiter.soulfiredspells.mixin.compat.apprentice.magic_spear;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.client.texture.SoulFirePalette;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.apprentice.ApprenticeEntitySoulMarker;
import jp.aquafactory.apprenticecodex.particle.AdditiveGlowParticleOptions;
import jp.aquafactory.apprenticecodex.spell.magicspear.MagicSpearMissileEntity;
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

@Mixin(MagicSpearMissileEntity.class)
public abstract class MagicSpearMixin extends Entity implements ApprenticeEntitySoulMarker {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(MagicSpearMissileEntity.class, EntityDataSerializers.BOOLEAN);


    public void sfs$setSoul(boolean b) {
        getEntityData().set(SFS_SOUL, b);
    }

    public boolean sfs$isSoul() {
        return getEntityData().get(SFS_SOUL);
    }


    public MagicSpearMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sfs$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SFS_SOUL, false);
    }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V",
            at = @At("RETURN"))
    private void sfs$mark(EntityType<?> type, Level level, CallbackInfo ci) {
        if (!level.isClientSide() && SFSFlag.shouldConvert()) {
            getEntityData().set(SFS_SOUL, true);
        }
    }

    @WrapOperation(method = "spawnBoostParticles", remap = false, require = 2, at = {
            @At(value = "INVOKE", target = "Ljp/aquafactory/apprenticecodex/spell/magicspear/MagicSpearMissileEntity;createBurnerRhombus(F)Ljp/aquafactory/apprenticecodex/particle/AdditiveGlowParticleOptions;"),
            @At(value = "INVOKE", target = "Ljp/aquafactory/apprenticecodex/spell/magicspear/MagicSpearMissileEntity;createBurnerSpark(F)Ljp/aquafactory/apprenticecodex/particle/AdditiveGlowParticleOptions;")
    })
    private AdditiveGlowParticleOptions sfs$recolorBoost(
            float size, Operation<AdditiveGlowParticleOptions> original) {
        var options = original.call(size);
        if (!getEntityData().get(SFS_SOUL)) {
            return options;
        }

        int abgr = 0xFF000000
                | (Math.round(options.blue() * 255F) << 16)
                | (Math.round(options.green() * 255F) << 8)
                | Math.round(options.red() * 255F);
        int mapped = SoulFirePalette.recolorAbgr(abgr);

        return new AdditiveGlowParticleOptions(
                options.type(), options.size(),
                (mapped & 0xFF) / 255F,
                ((mapped >>> 8) & 0xFF) / 255F,
                ((mapped >>> 16) & 0xFF) / 255F,
                options.whitenTicks(), options.lifetime(), options.lifetimeVariance(),
                options.minSizeMultiplier(), options.maxSizeMultiplier(),
                options.minAlpha(), options.maxAlpha(),
                options.fadeInEnd(), options.fadeOutStart(),
                options.endScaleMultiplier(), options.useLinearAlphaFade());
    }
}
