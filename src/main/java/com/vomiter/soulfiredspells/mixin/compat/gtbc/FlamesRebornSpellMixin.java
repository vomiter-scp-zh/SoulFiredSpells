package com.vomiter.soulfiredspells.mixin.compat.gtbc;

import com.gametechbc.gametechbcsspellbooks.init.GSSpells;
import com.gametechbc.gametechbcsspellbooks.spells.fire.FlamesRebornSpell;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FlamesRebornSpell.class)
public class FlamesRebornSpellMixin {
    @WrapMethod(method = "onServerCastTick")
    private void sfs$cast(Level level, int spellLevel, LivingEntity entity, MagicData playerMagicData, Operation<Void> original){
        boolean convert = SoulConversionHelpers.canConvertFireMagic(GSSpells.FLAMES_REBORN_SPELL.get())
                && SoulConversionHelpers.findSoulFlameConverter(entity).isPresent();
        try (var ignored = SFSFlag.enter(convert)) {
            original.call(level, spellLevel, entity, playerMagicData);
        }
    }
}
