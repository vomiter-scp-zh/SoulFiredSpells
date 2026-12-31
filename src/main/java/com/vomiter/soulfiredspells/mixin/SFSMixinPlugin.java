package com.vomiter.soulfiredspells.mixin;

import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public final class SFSMixinPlugin implements IMixinConfigPlugin {

    private static final String COMPAT = "com.vomiter.soulfiredspells.mixin.compat.";

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.equals(COMPAT + "spellbullet.ApprenticeSpellBulletMixin")) {
            return isLoaded("irons_spell_bullet") && isLoaded("apprenticecodex");
        }
        if (mixinClassName.startsWith(COMPAT + "hazen.")) {
            return isLoaded("hazennstuff");
        }
        if (mixinClassName.startsWith(COMPAT + "apprentice.")) {
            return isLoaded("apprenticecodex");
        }
        if (mixinClassName.startsWith(COMPAT + "spellbullet.")) {
            return isLoaded("irons_spell_bullet");
        }
        if (mixinClassName.startsWith(COMPAT + "gtbc.")) {
            return isLoaded("gametechbcs_spellbooks");
        }
        return true;
    }

    private static boolean isLoaded(String modId) {
        return LoadingModList.get().getModFileById(modId) != null;
    }

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
