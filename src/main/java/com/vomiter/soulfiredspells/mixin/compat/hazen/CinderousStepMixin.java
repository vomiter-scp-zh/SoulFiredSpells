package com.vomiter.soulfiredspells.mixin.compat.hazen;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.hazen.hazennstuff.Spells.Schools.Fire.CinderousStepSpell;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = CinderousStepSpell.class, remap = false)
public class CinderousStepMixin {
    @WrapMethod(method = "onClientPreCast")
    private void sfs$smoke(Level level, int spellLevel, LivingEntity caster, InteractionHand hand,
                           MagicData data, Operation<Void> original) {
        boolean soul = SoulConversionHelpers.canConvertFireMagic((AbstractSpell) (Object) this)
                && SoulConversionHelpers.findSoulFlameConverter(caster).isPresent();
        try (var ignored = SFSFlag.enter(soul)) {
            original.call(level, spellLevel, caster, hand, data);
        }
    }
}
