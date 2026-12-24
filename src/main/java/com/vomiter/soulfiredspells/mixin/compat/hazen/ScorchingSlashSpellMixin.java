package com.vomiter.soulfiredspells.mixin.compat.hazen;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.compat.hazen.HazenRegistries;
import net.hazen.hazennstuff.Particle.SlashParticles.Spells.ScorchingSlash.ScorchingSlashOptions;
import net.hazen.hazennstuff.Spells.Schools.Fire.ScorchingSlashSpell;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ScorchingSlashSpell.class, remap = false)
public class ScorchingSlashSpellMixin {
    @WrapOperation(method = "onCast", at = @At(value = "NEW",
            target = "(FFFZZF)Lnet/hazen/hazennstuff/Particle/SlashParticles/Spells/ScorchingSlash/ScorchingSlashOptions;"))
    private ScorchingSlashOptions sfs$slash(float x, float y, float z, boolean mirror, boolean vertical, float scale,
                                          Operation<ScorchingSlashOptions> original) {
        var options = original.call(x, y, z, mirror, vertical, scale);
        return SFSFlag.shouldConvert() ? new HazenRegistries.SoulSlash(options) : options;
    }
}
