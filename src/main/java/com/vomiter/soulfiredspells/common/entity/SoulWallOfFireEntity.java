package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.mixin.spell.wall_of_fire.WallOfFireEntityAccessor;
import io.redspace.ironsspellbooks.entity.spells.ShieldPart;
import io.redspace.ironsspellbooks.entity.spells.wall_of_fire.WallOfFireEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;

public class SoulWallOfFireEntity extends WallOfFireEntity implements IEntityInheritor {
    public SoulWallOfFireEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void inherit(Entity entity) {
        IEntityInheritor.super.inherit(entity);
        if (entity instanceof WallOfFireEntity wall) {
            var data = (WallOfFireEntityAccessor) wall;
            moveTo(wall.position());
            setOwner(wall.getOwner());
            anchorPoints = new ArrayList<>(data.sfs$getAnchorPoints());
            damage = data.sfs$getDamage();
            lifetime = data.sfs$getLifetime();
            // Parts must belong to this wall, rather than the replaced entity.
            createShield();
        }
    }

    @Override
    public void createShield() {
        partPositions.clear();
        subEntities = new ShieldPart[0];
        super.createShield();
    }

    @Override
    public void tick() {
        try (var ignored = SFSFlag.enter(true)) {
            super.tick();
        }
    }
}
