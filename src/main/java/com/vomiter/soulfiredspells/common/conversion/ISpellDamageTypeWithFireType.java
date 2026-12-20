package com.vomiter.soulfiredspells.common.conversion;

import net.minecraft.resources.ResourceLocation;

public interface ISpellDamageTypeWithFireType {

    void sfs$setFireType(ResourceLocation fireType);

    ResourceLocation sfs$getFireType();
}
