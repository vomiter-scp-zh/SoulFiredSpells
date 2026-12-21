package com.vomiter.soulfiredspells.mixin.core;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    @WrapMethod(method = "addFreshEntity")
    private boolean sfs$addFreshEntity(Entity entity, Operation<Boolean> original){
        Entity converted = SoulConversionHelpers.convertOrRemain(entity);
        boolean added = original.call(converted);
        if (added && converted != entity && !converted.isRemoved()) {
            SoulConversionHelpers.recordEntityConversion((ServerLevel) (Object) this, entity, converted);
        }
        return added;
    }
}
