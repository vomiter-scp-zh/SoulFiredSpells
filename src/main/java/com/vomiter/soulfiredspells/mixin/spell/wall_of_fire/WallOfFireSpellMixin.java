package com.vomiter.soulfiredspells.mixin.spell.wall_of_fire;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.ICastDataSerializable;
import io.redspace.ironsspellbooks.capabilities.magic.RecastInstance;
import io.redspace.ironsspellbooks.capabilities.magic.RecastResult;
import io.redspace.ironsspellbooks.spells.fire.WallOfFireSpell;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = WallOfFireSpell.class, remap = false)
public class WallOfFireSpellMixin {
    @WrapMethod(method = "onRecastFinished")
    private void sfs$finishRecast(ServerPlayer player, RecastInstance recast,
                                  RecastResult result, ICastDataSerializable castData,
                                  Operation<Void> original) {
        // Timeout completion runs outside AbstractSpell.castSpell.
        try (var ignored = SFSFlag.enter(SoulConversionHelpers.canConvertFireMagic((AbstractSpell) (Object) this)
                && SoulConversionHelpers.findSoulFlameConverter(player).isPresent())) {
            original.call(player, recast, result, castData);
        }
    }
}
