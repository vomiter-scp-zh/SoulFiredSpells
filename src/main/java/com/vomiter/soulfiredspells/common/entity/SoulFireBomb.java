package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireBomb;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class SoulFireBomb extends FireBomb implements IEntityInheritor {
    public SoulFireBomb(EntityType<? extends Projectile> pEntityType, Level pLevel) {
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
    public void inherit(Entity entity) {
        IEntityInheritor.super.inherit(entity);
        if (entity instanceof FireBomb bomb){
            setExplosionRadius(bomb.getExplosionRadius());
            setAoeDamage(bomb.getAoeDamage());
        }
    }

    @Override
    public void createFireField(Vec3 location) {
        try(var ignored = SFSFlag.enter(true)) {
            super.createFireField(location);
        }
    }
}
