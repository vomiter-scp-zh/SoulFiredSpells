package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.fireball.MagicFireball;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

public class SoulMagicFireBall extends MagicFireball implements IEntityInheritor {
    public SoulMagicFireBall(EntityType<? extends Projectile> pEntityType, Level pLevel) {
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

}
