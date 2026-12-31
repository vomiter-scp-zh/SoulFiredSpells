package com.vomiter.soulfiredspells.mixin.core;

import com.vomiter.soulfiredspells.common.conversion.ISpellDamageTypeWithFireType;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import it.crystalnest.soul_fire_d.api.FireManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpellDamageSource.class)
public class SpellDamageSourceMixin implements ISpellDamageTypeWithFireType {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sfs$initDamageSource(Entity directEntity, Entity causingEntity, Vec3 damageSourcePosition, AbstractSpell spell, CallbackInfo ci){
        if (SFSFlag.shouldConvert()){
            sfs$setFireType(FireManager.SOUL_FIRE_TYPE);
        }
    }


    @Unique ResourceLocation sfs$fireType = FireManager.DEFAULT_FIRE_TYPE;

    @Override
    public void sfs$setFireType(ResourceLocation fireType) {
        sfs$fireType = fireType;
    }

    @Override
    public ResourceLocation sfs$getFireType() {
        return sfs$fireType;
    }
}
