package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AbstractSpell.class)
public class AbstractSpellMixin {
    @WrapMethod(method = "castSpell")
    private void sfs$castSpell(Level world, int spellLevel, ServerPlayer serverPlayer, CastSource castSource, boolean triggerCooldown, Operation<Void> original){
        var spell = (AbstractSpell) (Object) this;
        boolean soulConversion = spell.getSchoolType() == SchoolRegistry.FIRE.get()
                && SoulConversionHelpers.findSoulFlameConverter(serverPlayer).isPresent();
        try(var ignore = SFSFlag.enter(soulConversion)){
            original.call(world, spellLevel, serverPlayer, castSource, triggerCooldown);
        }
    }
}
