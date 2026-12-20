package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import io.redspace.ironsspellbooks.entity.spells.firebolt.FireboltProjectile;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;

public class SoulFireBoltProjectile extends FireboltProjectile implements IEntityInheritor {
    public SoulFireBoltProjectile(EntityType<? extends FireboltProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public SoulFireBoltProjectile(Level instance) {
        super(SFSEntities.SOUL_FIREBOLT.get(), instance);
    }

    @Override
    public void trailParticles() {
        try(SFSFlag ignore = SFSFlag.enter(true)) {
            super.trailParticles();
        }
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        try(SFSFlag ignore = SFSFlag.enter(true)) {
            super.onHitEntity(entityHitResult);
        }
    }

    @Override
    public void impactParticles(double x, double y, double z) {
        try(SFSFlag ignore = SFSFlag.enter(true)) {
            super.impactParticles(x, y, z);
        }
    }
}
