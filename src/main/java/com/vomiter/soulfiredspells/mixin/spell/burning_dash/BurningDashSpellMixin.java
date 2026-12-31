package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import io.redspace.ironsspellbooks.spells.fire.BurningDashSpell;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BurningDashSpell.class,  remap = false)
public class BurningDashSpellMixin {
    @WrapOperation(method = "onCast", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/capabilities/magic/SyncedSpellData;setSpinAttackType(Lio/redspace/ironsspellbooks/player/SpinAttackType;)V"))
    private void sfs$setSpinType(SyncedSpellData instance, SpinAttackType spinAttackType, Operation<Void> original){
        original.call(instance, SFSFlag.shouldConvert()? SoulConversionHelpers.SOUL_FIRE_SPIN_ATTACK : spinAttackType);
    }

}
