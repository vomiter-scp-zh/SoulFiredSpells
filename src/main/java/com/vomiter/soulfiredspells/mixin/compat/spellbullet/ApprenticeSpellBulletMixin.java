    package com.vomiter.soulfiredspells.mixin.compat.spellbullet;

import com.ironsspellbullet.compat.addon.ApprenticeCodexHandler;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.ICompatEntitySoulMarker;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Supplier;

@Mixin(value = ApprenticeCodexHandler.class, remap = false)
public abstract class ApprenticeSpellBulletMixin {
    @WrapOperation(method = "launchThermalProcess",
            at = @At(value = "INVOKE", target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager;refreshOrRegisterEntity(Lnet/minecraft/world/entity/LivingEntity;Ljava/lang/String;ILjava/util/function/Supplier;)Lnet/minecraft/world/entity/Entity;"))
    private static Entity sfs$refreshThermalProcess(LivingEntity shooter, String expectedClassName, int maxTicks,
                                                    Supplier<?> factory, Operation<Entity> original) {
        Entity thrower = original.call(shooter, expectedClassName, maxTicks, factory);
        if (thrower instanceof ICompatEntitySoulMarker state) {
            state.sfs$setSoul(SFSFlag.shouldConvert());
        }
        return thrower;
    }
}
