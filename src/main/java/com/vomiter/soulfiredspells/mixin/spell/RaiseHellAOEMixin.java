package com.vomiter.soulfiredspells.mixin.spell;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.FireEruptionAoe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireEruptionAoe.class)
public class RaiseHellAOEMixin {
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/api/util/Utils;createTremorBlockWithState(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;F)V"))
    private void sfs$tremor(Level level, BlockState state, BlockPos blockPos, float impulseStrength, Operation<Void> original){
        if (SFSFlag.shouldConvert() && state.is(Blocks.FIRE)){
            original.call(level, Blocks.SOUL_FIRE.defaultBlockState(), blockPos, impulseStrength);
            return;
        }

        original.call(level, state, blockPos, impulseStrength);
    }
}
