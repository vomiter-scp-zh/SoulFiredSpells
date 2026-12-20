package com.vomiter.soulfiredspells.mixin.spell.burning_dash;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.client.texture.SoulFireTextures;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.api.spells.ICastData;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import io.redspace.ironsspellbooks.spells.fire.BurningDashSpell;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BurningDashSpell.class)
public class BurningDashSpellMixin {
    @WrapMethod(method = "ambientParticles")
    private static void sfs$particle(ClientLevel level, LivingEntity entity, Operation<Void> original){
        try(var ignored = SFSFlag.enter(SoulConversionHelpers.findSoulFlameConverter(entity).isPresent())){
            original.call(level, entity);
        }
    }

    @WrapOperation(method = "onCast", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/capabilities/magic/SyncedSpellData;setSpinAttackType(Lio/redspace/ironsspellbooks/player/SpinAttackType;)V"))
    private void sfs$setSpinType(SyncedSpellData instance, SpinAttackType spinAttackType, Operation<Void> original){
        original.call(instance, SFSFlag.shouldConvert()? SoulConversionHelpers.INSTANCE: spinAttackType);
    }

    @Inject(method = "onClientCast", at = @At("HEAD"))
    private void sfs$registerTexture(Level level, int spellLevel, LivingEntity entity, ICastData castData, CallbackInfo ci){
        SoulFireTextures.texture(SpinAttackType.FIRE.textureId());
    }
}
