package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.config.SFSServerConfig;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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

    @Inject(method = "castSpell", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/api/spells/AbstractSpell;onCast(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/spells/CastSource;Lio/redspace/ironsspellbooks/api/magic/MagicData;)V", shift = At.Shift.AFTER))
    private void sfs$consumeConverterDurability(Level world, int spellLevel, ServerPlayer serverPlayer, CastSource castSource, boolean triggerCooldown, CallbackInfo ci){
        if (SFSFlag.shouldConvert() && SFSServerConfig.CONSUME_CONVERTER_DURABILITY.get()) {
            SoulConversionHelpers.findSoulFlameConverter(serverPlayer).ifPresent(
                    slotResult -> slotResult.stack().hurtAndBreak(1, serverPlayer.serverLevel(), serverPlayer, (item)->{})
            );
        }
    }
}
