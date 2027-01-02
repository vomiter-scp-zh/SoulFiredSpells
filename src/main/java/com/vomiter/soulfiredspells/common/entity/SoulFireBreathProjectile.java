package com.vomiter.soulfiredspells.common.entity;

import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.mixin.spell.fire_breath.FireBreathProjectileAccessor;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.entity.spells.AbstractConeProjectile;
import io.redspace.ironsspellbooks.entity.spells.fire_breath.FireBreathProjectile;
import io.redspace.ironsspellbooks.spells.EntityCastData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SoulFireBreathProjectile extends FireBreathProjectile implements IEntityInheritor {
    public SoulFireBreathProjectile(EntityType<? extends AbstractConeProjectile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void inherit(Entity entity) {
        IEntityInheritor.super.inherit(entity);
        if (entity instanceof FireBreathProjectile breathProjectile && breathProjectile instanceof FireBreathProjectileAccessor accessor){
            setOwner(breathProjectile.getOwner());
            setPos(breathProjectile.position());
            setDamage(accessor.sfs$getDamage());

            if (breathProjectile.getOwner() != null && breathProjectile.getOwner() instanceof ServerPlayer serverPlayer){
                MagicData data = MagicData.getPlayerMagicData(serverPlayer);
                data.setAdditionalCastData(new EntityCastData(this));
            }
        }
    }

    @Override
    public void spawnParticles() {
        try(var ignored = SFSFlag.enter(true)) {
            super.spawnParticles();
        }
    }

    @Override
    public void tick() {
        try(var ignored = SFSFlag.enter(true)) {
            super.tick();
        }
    }
}
