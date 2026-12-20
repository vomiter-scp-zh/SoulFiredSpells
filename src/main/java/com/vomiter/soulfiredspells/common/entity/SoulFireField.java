package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireField;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class SoulFireField extends FireField implements IEntityInheritor {
    public SoulFireField(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void inherit(Entity entity) {
        IEntityInheritor.super.inherit(entity);
        if (entity instanceof FireField field){
            setOwner(field.getOwner());
            setRadius(field.getRadius());
            setDuration(field.getDuration());
            setDamage(field.getDamage());
            if (field.isCircular()) setCircular();
            moveTo(field.position());
        }
    }

    @Override
    public void tick() {
        try(SFSFlag ignore = SFSFlag.enter(true)) {
            super.tick();
        }
    }
}
