package com.vomiter.soulfiredspells.compat;

import net.minecraft.world.entity.Entity;

public interface ICompatEntitySoulMarker {
    void sfs$setSoul(boolean soul);

    boolean sfs$isSoul();

    static boolean isSoul(Entity entity) {
        return entity instanceof ICompatEntitySoulMarker marker && marker.sfs$isSoul();
    }
}
