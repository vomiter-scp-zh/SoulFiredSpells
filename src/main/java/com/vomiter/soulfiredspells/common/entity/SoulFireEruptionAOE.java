package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.entity.spells.FireEruptionAoe;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class SoulFireEruptionAOE extends FireEruptionAoe implements IEntityInheritor{
    public SoulFireEruptionAOE(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void inherit(Entity entity) {
        IEntityInheritor.super.inherit(entity);
        if (entity instanceof FireEruptionAoe aoe){
            setOwner(aoe.getOwner());
            setDamage(aoe.getDamage());
            moveTo(aoe.position());
            setRadius(aoe.getRadius());
        }
    }

    @Override
    public void tick() {
        try(SFSFlag ignore = SFSFlag.enter(true)) {
            super.tick();
        }
    }
}
