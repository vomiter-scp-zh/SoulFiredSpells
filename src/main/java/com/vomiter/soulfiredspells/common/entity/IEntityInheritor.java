package com.vomiter.soulfiredspells.common.entity;

import io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile;
import net.minecraft.world.entity.Entity;

public interface IEntityInheritor {
    default void inherit(Entity entity){
        if (this instanceof AbstractMagicProjectile projectile && entity instanceof AbstractMagicProjectile projectile1){
            projectile.setOwner(projectile1.getOwner());
            projectile.setPos(projectile1.position());
            projectile.setDeltaMovement(projectile1.getDeltaMovement());
            projectile.setDamage(projectile1.getDamage());
            projectile.setExplosionRadius(projectile1.getExplosionRadius());
            projectile.setCursorHoming(projectile1.isCursorHoming());
        }
    };
}
