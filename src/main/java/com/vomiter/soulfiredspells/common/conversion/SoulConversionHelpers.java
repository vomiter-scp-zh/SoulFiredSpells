package com.vomiter.soulfiredspells.common.conversion;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

import java.util.Optional;
import java.util.function.Predicate;

public final class SoulConversionHelpers {
    public static final TagKey<Item> SOUL_FLAME_CONVERTER = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "soul_flame_converter")
    );
    public static SpinAttackType SOUL_FIRE_SPIN_ATTACK = new SpinAttackType(
            ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "textures/soul_fire/" + SpinAttackType.FIRE.textureId().getNamespace() + "/"
                    + SpinAttackType.FIRE.textureId().getPath().substring("textures/".length())), SpinAttackType.FIRE.fullbright());

    private SoulConversionHelpers() {}

    public static void interuptFireMagic(ServerPlayer player) {
        if (isCastingFire(MagicData.getPlayerMagicData(player))) {
            Utils.serverSideCancelCast(player);
        }
    }

    private static boolean isCastingFire(MagicData data) {
        return data.isCasting() && data.getCastingSpell().getSpell().getSchoolType() == SchoolRegistry.FIRE.get();
    }

    /** Finds the first equipped converter, in Curios' native search order. */
    public static Optional<SlotResult> findSoulFlameConverter(LivingEntity entity) {
        return findSoulFlameConverter(entity, stack -> !stack.isEmpty());
    }

    /** Finds the first equipped converter that also passes the caller's stack filter. */
    public static Optional<SlotResult> findSoulFlameConverter(LivingEntity entity, Predicate<ItemStack> filter) {
        return CuriosApi.getCuriosInventory(entity)
                .flatMap(inventory -> inventory.findFirstCurio(stack -> stack.is(SOUL_FLAME_CONVERTER) && filter.test(stack)));
    }

    public static Entity convertOrRemain(Entity originalEntity){
        return SFSFlag.shouldConvert()? SFSEntities.convert(originalEntity): originalEntity;
    }

    public static ParticleOptions convertOrRemain(ParticleOptions options){
        return SFSFlag.shouldConvert()? SFSParticles.convert(options): options;
    }

    public static void onChangeCurios(CurioChangeEvent event){
        boolean changedConverter = event.getFrom().is(SOUL_FLAME_CONVERTER) || event.getTo().is(SOUL_FLAME_CONVERTER);

        if (changedConverter && findSoulFlameConverter(event.getEntity()).isEmpty() && event.getEntity() instanceof ServerPlayer player) interuptFireMagic(player);
    }
}
