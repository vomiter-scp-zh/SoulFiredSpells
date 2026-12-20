package com.vomiter.soulfiredspells.mixin.spell.fire_breath;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSBlocks;
import io.redspace.ironsspellbooks.entity.spells.fire_breath.FireBreathProjectile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireBreathProjectile.class)
public class FireBreathProjectileMixin {
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlockAndUpdate(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean sfs$setBlock(Level instance, BlockPos pos, BlockState state, Operation<Boolean> original){
        return original.call(instance, pos, SFSFlag.shouldConvert()? SFSBlocks.SORCERY_SOUL_FIRE.get().defaultBlockState(): state);
    }
}
