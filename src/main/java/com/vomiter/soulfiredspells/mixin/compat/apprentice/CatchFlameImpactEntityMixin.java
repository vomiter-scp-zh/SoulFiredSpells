package com.vomiter.soulfiredspells.mixin.compat.apprentice;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.client.texture.SoulFirePalette;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import jp.aquafactory.apprenticecodex.spell.catchflame.CatchFlameImpactEntity;
import jp.aquafactory.apprenticecodex.spell.shock.ShockImpactParticles;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CatchFlameImpactEntity.class)
public abstract class CatchFlameImpactEntityMixin extends Entity {
    @Unique
    private static final EntityDataAccessor<Boolean> SFS_SOUL =
            SynchedEntityData.defineId(CatchFlameImpactEntity.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final ShockImpactParticles.Palette SFS_SOUL_PALETTE =
            new ShockImpactParticles.Palette(0.16F, 0.72F, 1.0F);

    protected CatchFlameImpactEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void sfs$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SFS_SOUL, false);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void sfs$mark(EntityType<?> type, Level level, CallbackInfo ci) {
        if (!level.isClientSide && SFSFlag.shouldConvert()) {
            getEntityData().set(SFS_SOUL, true);
        }
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", remap = false,
            target = "Ljp/aquafactory/apprenticecodex/spell/shock/ShockImpactParticles;spawn(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljp/aquafactory/apprenticecodex/spell/shock/ShockImpactParticles$Palette;)V"))
    private void sfs$colorImpact(Level level, Vec3 position, Vec3 incoming,
                                 ShockImpactParticles.Palette palette, Operation<Void> original) {
        var color = getEntityData().get(SFS_SOUL) ? sfs$recolor(palette) : palette;
        original.call(level, position, incoming, color);
    }

    @Unique
    private static ShockImpactParticles.Palette sfs$recolor(ShockImpactParticles.Palette palette) {
        int abgr = 0xFF000000
                | (Math.round(palette.blue() * 255F) << 16)
                | (Math.round(palette.green() * 255F) << 8)
                | Math.round(palette.red() * 255F);
        int mapped = SoulFirePalette.recolorAbgr(abgr);
        return new ShockImpactParticles.Palette(
                (mapped & 0xFF) / 255F,
                ((mapped >>> 8) & 0xFF) / 255F,
                ((mapped >>> 16) & 0xFF) / 255F
        );
    }}
