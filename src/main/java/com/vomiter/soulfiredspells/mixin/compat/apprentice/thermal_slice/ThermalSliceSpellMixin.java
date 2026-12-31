package com.vomiter.soulfiredspells.mixin.compat.apprentice.thermal_slice;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import jp.aquafactory.apprenticecodex.spell.thermalslice.ThermalSlice;
import jp.aquafactory.apprenticecodex.spell.thermalslice.ThermalSliceKatanaEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ThermalSlice.class, remap = false)
public abstract class ThermalSliceSpellMixin {
    @Inject(method = "onInitialCastWithWeapon(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/magic/MagicData;Ljp/aquafactory/apprenticecodex/spell/thermalslice/ThermalSliceKatanaEntity;)V",
            at = @At("HEAD"), remap = false)
    private void sfs$mark(Level level, int spellLevel, LivingEntity caster, MagicData magicData,
                                       ThermalSliceKatanaEntity katana, CallbackInfo ci) {
        // The katana already exists from onServerPreCast; mark it during the committed cast.
        ((ICompatEntitySoulMarker) katana).sfs$setSoul(SFSFlag.shouldConvert());
    }

    @Inject(method = "onCastNoWeapon(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/magic/MagicData;)Ljp/aquafactory/apprenticecodex/spell/thermalslice/ThermalSliceKatanaEntity;", at = @At("RETURN"))
    private void sfs$mark(Level level, int spellLevel, LivingEntity entity, MagicData playerMagicData, CallbackInfoReturnable<ThermalSliceKatanaEntity> cir){
        ((ICompatEntitySoulMarker) cir.getReturnValue()).sfs$setSoul(SFSFlag.shouldConvert());
    }
}
