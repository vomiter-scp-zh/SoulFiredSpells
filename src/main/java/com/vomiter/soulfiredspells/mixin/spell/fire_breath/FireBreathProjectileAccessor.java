package com.vomiter.soulfiredspells.mixin.spell.fire_breath;

import io.redspace.ironsspellbooks.entity.spells.AbstractConeProjectile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractConeProjectile.class)
public interface FireBreathProjectileAccessor {
    @Accessor("damage")
    float sfs$getDamage();

}
