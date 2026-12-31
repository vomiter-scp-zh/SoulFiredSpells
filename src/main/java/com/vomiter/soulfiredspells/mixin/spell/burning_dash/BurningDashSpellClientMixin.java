package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.player.ClientMagicData;
import io.redspace.ironsspellbooks.spells.fire.BurningDashSpell;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = BurningDashSpell.class, remap = false)
public class BurningDashSpellClientMixin {
    @WrapMethod(method = "ambientParticles")
    private static void sfs$particle(ClientLevel level, LivingEntity entity, Operation<Void> original){
        var type = ClientMagicData
                .getSyncedSpellData(entity)
                .getSpinAttackType();
        try(var ignored = SFSFlag.enter(type.textureId().equals(SoulConversionHelpers.SOUL_FIRE_SPIN_ATTACK.textureId()))){
            original.call(level, entity);
        }
    }

}
