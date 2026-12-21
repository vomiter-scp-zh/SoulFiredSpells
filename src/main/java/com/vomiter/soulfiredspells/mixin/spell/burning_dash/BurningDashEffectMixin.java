package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.entity.IMagicEntity;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.effect.BurningDashEffect;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BurningDashEffect.class)
public class BurningDashEffectMixin {
    @WrapMethod(method = "applyEffectTick")
    private boolean sfs$applyEffect(LivingEntity livingEntity, int amplifier, Operation<Boolean> original){
        SyncedSpellData synced;
        if (livingEntity instanceof IMagicEntity caster) {
            synced = caster.getMagicData().getSyncedData();
        } else if (livingEntity instanceof ServerPlayer player) {
            synced = MagicData.getPlayerMagicData(player).getSyncedData();
        } else {
            synced = null;
        }
        try(var ignored = SFSFlag.enter(synced != null && synced.getSpinAttackType().textureId().equals(SoulConversionHelpers.SOUL_FIRE_SPIN_ATTACK.textureId()))) {
            return original.call(livingEntity, amplifier);
        }
    }
}
