package com.vomiter.soulfiredspells.mixin.spell.wall_of_fire;

import io.redspace.ironsspellbooks.entity.spells.wall_of_fire.WallOfFireEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(WallOfFireEntity.class)
public interface WallOfFireEntityAccessor {
    @Accessor("anchorPoints")
    List<Vec3> sfs$getAnchorPoints();

    @Accessor("damage")
    float sfs$getDamage();

    @Accessor("lifetime")
    int sfs$getLifetime();
}
