package com.vomiter.soulfiredspells.mixin.compat.spellbullet;

import com.ironsspellbullet.component.SpellChamberData;
import com.ironsspellbullet.event.GunplayEvents;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.irons_artifice.api.BulletImpactEvent;
import io.redspace.irons_artifice.api.ComposeShotEvent;
import io.redspace.irons_artifice.data.ComponentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GunplayEvents.class)
public class GunPlayEventMixin {
    @Shadow
    @Final
    public static ComponentType<SpellChamberData.SpellSlotEntry> SHOT_SPELL;
    @Shadow
    @Final
    public static ComponentType<Boolean> LAUNCHED_AS_PROJECTILE;
    @Unique
    ComponentType<Boolean> CONVERTED_TO_SOUL = new ComponentType<>(ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "bullet_converted"), () -> false);

    @Inject(method = "onComposeShot", at = @At("RETURN"))
    private void sfs$markSoul(ComposeShotEvent event, CallbackInfo ci){
        var profile = event.getShotProfile();
        var spell = profile.components().getOrDefault(SHOT_SPELL);
        var projectile = profile.components().getOrDefault(LAUNCHED_AS_PROJECTILE);
        if (projectile) return;
        if (spell != null && spell.hasSpell()
                && SoulConversionHelpers.canConvertFireMagic(spell.getSpell())
                && event.getEntity().level() instanceof ServerLevel serverLevel){
            SoulConversionHelpers.findSoulFlameConverter(event.getEntity()).ifPresent(slotResult -> {
                SoulConversionHelpers.consumeConverterDurability(serverLevel, event.getEntity(), slotResult, spell.getSpell());
                profile.components().set(CONVERTED_TO_SOUL, true);
            });
        }
    }

    @WrapMethod(method = "onBulletImpact")
    private void sfs$bulletImpat(BulletImpactEvent event, Operation<Void> original){
        try(var ignore = SFSFlag.enter(event.getBullet().getProfile().components().getOrDefault(CONVERTED_TO_SOUL))){
            original.call(event);
        }
    }
}
