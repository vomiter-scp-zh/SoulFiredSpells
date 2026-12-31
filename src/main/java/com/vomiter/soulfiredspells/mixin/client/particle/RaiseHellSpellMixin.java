package com.vomiter.soulfiredspells.mixin.client.particle;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.spells.fire.RaiseHellSpell;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = RaiseHellSpell.class, remap = false)
public class RaiseHellSpellMixin {
    @WrapMethod(method = "ambientParticles")
    private static void sfs$ambientParticles(LivingEntity entity, SyncedSpellData spellData,
                                             Operation<Void> original) {
        // These particles are emitted by the client tick, outside castSpell.
        try (var ignored = SFSFlag.enter(SoulConversionHelpers.canConvertFireMagic(SpellRegistry.RAISE_HELL_SPELL.get())
                && SoulConversionHelpers.findSoulFlameConverter(entity).isPresent())) {
            original.call(entity, spellData);
        }
    }
}
