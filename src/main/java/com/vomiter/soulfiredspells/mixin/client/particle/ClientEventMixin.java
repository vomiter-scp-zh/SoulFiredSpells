package com.vomiter.soulfiredspells.mixin.client.particle;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.player.ClientPlayerEvents;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEvents.class)
public class ClientEventMixin {
    @WrapOperation(method = "lambda$onPlayerTick$1", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/player/SpinAttackType;equals(Ljava/lang/Object;)Z"))
    private static boolean sfs$addAmbient(SpinAttackType instance, Object o, Operation<Boolean> original){
        if (original.call(instance, o)) return true;
        if (o instanceof SpinAttackType anotherType
                && anotherType.textureId().equals(SpinAttackType.FIRE.textureId())
                && instance.textureId().equals(SoulConversionHelpers.SOUL_FIRE_SPIN_ATTACK.textureId())
        ){
            return true;
        }
        return false;
    }
}
