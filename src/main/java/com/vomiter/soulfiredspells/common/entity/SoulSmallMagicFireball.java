package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSBlocks;
import io.redspace.ironsspellbooks.config.ServerConfigs;
import io.redspace.ironsspellbooks.entity.spells.fireball.SmallMagicFireball;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

public class SoulSmallMagicFireball extends SmallMagicFireball implements IEntityInheritor{
    public SoulSmallMagicFireball(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void trailParticles() {
        try(var ignored = SFSFlag.enter(true)) {
            super.trailParticles();
        }
    }

    @Override
    protected void onHit(@NotNull HitResult hitResult) {
        try(var ignored = SFSFlag.enter(true)) {
            super.onHit(hitResult);
        }
    }


    @Override
    protected void onHitBlock(BlockHitResult pResult) {
        super.onHitBlock(pResult);
        if (!this.level().isClientSide() && ServerConfigs.SPELL_GREIFING.get()) {
            BlockPos blockpos = pResult.getBlockPos().relative(pResult.getDirection());
            if (this.level().isEmptyBlock(blockpos) || this.level().getBlockState(blockpos).is(Blocks.FIRE)) {
                this.level().setBlockAndUpdate(blockpos, SFSBlocks.SORCERY_SOUL_FIRE.get().defaultBlockState());
            }
        }
    }
}
