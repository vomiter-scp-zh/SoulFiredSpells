package com.vomiter.soulfiredspells.mixin.compat.gtbc;

import com.gametechbc.gametechbcsspellbooks.effects.MeteorStorm.MeteorStormEffect;
import com.gametechbc.gametechbcsspellbooks.init.GSSpells;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MeteorStormEffect.class)
public class MeteorStormEffectMixin {
    @WrapMethod(method = "summonProjectiles")
    private void sfs$summonMeteor(ServerLevel serverLevel, LivingEntity meteorStormEntity, int amplifier, Operation<Void> original){
        boolean canConvert = SoulConversionHelpers.canConvertFireMagic(GSSpells.METEOR_STORM_SPELL.get());
        var converterSlot = SoulConversionHelpers.findSoulFlameConverter(meteorStormEntity);
        try(var ignore = SFSFlag.enter(canConvert && converterSlot.isPresent())) {
            original.call(serverLevel, meteorStormEntity, amplifier);
        }
        if (canConvert && converterSlot.isPresent()){
            SoulConversionHelpers.consumeConverterDurability(serverLevel, meteorStormEntity, converterSlot.get(), GSSpells.METEOR_STORM_SPELL.get());
        }
    }
}
