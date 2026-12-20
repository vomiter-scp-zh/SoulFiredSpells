package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowProjectile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

public class SoulFireArrowProjectile extends FireArrowProjectile implements IEntityInheritor{
    public SoulFireArrowProjectile(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public SoulFireArrowProjectile(Level instance) {
        super(SFSEntities.SOUL_FIRE_ARROW.get(), instance);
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
