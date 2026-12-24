package com.vomiter.soulfiredspells.mixin.compat.spellbullet;

import com.ironsspellbullet.spell.SpellProjectileFactory;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SpellProjectileFactory.class)
public class SpellProjectileFactoryMixin {
    @WrapMethod(method = "tryLaunchProjectile(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lio/redspace/ironsspellbooks/api/spells/AbstractSpell;IIFZ)Z")
    private static boolean sfs$launch(ServerLevel level, LivingEntity shooter, Vec3 origin, Vec3 direction, AbstractSpell spell, int spellLevel, int projectileCount, float spread, boolean congreveOvercharge, Operation<Boolean> original){
        boolean convert = SoulConversionHelpers.canConvertFireMagic(spell)
                && SoulConversionHelpers.findSoulFlameConverter(shooter).isPresent();
        try (var ignore = SFSFlag.enter(convert)) {
            return original.call(level, shooter, origin, direction, spell, spellLevel, projectileCount, spread, congreveOvercharge);
        }
    }
}
