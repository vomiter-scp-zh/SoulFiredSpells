package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import it.crystalnest.soul_fire_d.api.FireManager;
import it.crystalnest.prometheus.api.type.FireTypeChanger;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow
    public abstract Level level();

    @WrapMethod(method = {"igniteForTicks", "setRemainingFireTicks"})
    private void sfs$setOnFire(int ticks, Operation<Void> original){
        original.call(ticks);
        if (SFSFlag.shouldConvert()){
            var self = (Entity)(Object)this;
            ((FireTypeChanger)self).setFireType(FireManager.ensure(FireManager.SOUL_FIRE_TYPE));
        }
    }
}
