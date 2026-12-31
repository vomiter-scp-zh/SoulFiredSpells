package com.vomiter.soulfiredspells.mixin.spell;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.spells.fire.BlazeStormSpell;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = BlazeStormSpell.class, remap = false)
public class BlazeStormSpellMixin {
    @WrapMethod(method = "shootBlazeFireball")
    private void sfs$shootBlazeFireball(Level world, int spellLevel, LivingEntity entity, Operation<Void> original){
        boolean soulConversion = SoulConversionHelpers.canConvertFireMagic((AbstractSpell) (Object) this)
                && SoulConversionHelpers.findSoulFlameConverter(entity).isPresent();
        try(var ignore = SFSFlag.enter(soulConversion)){
            original.call(world, spellLevel, entity);
        }
    }
}
