package com.vomiter.soulfiredspells.mixin.spell.fire_breath;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.ICastData;
import io.redspace.ironsspellbooks.spells.fire.FireBreathSpell;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = FireBreathSpell.class, remap = false)
public class FireBreathSpellMixin {
    @WrapOperation(method = "onCast", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/api/magic/MagicData;setAdditionalCastData(Lio/redspace/ironsspellbooks/api/spells/ICastData;)V"))
    private void sfs$onCast(MagicData instance, ICastData newCastData, Operation<Void> original){
        if (SFSFlag.shouldConvert()) return;
        original.call(instance, newCastData);
    }
}
