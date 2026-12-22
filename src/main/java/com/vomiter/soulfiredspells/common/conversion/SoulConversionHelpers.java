package com.vomiter.soulfiredspells.common.conversion;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.entity.IEntityInheritor;
import com.vomiter.soulfiredspells.config.SFSServerConfig;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import com.vomiter.soulfiredspells.registry.SFSRegistries;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.config.ServerConfigs;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;

public final class SoulConversionHelpers {
    private static final Set<String> CONVERTABLE_FIRE_MAGIC = Set.of(
            "irons_spellbooks:blaze_storm",
            "irons_spellbooks:burning_dash",
            "irons_spellbooks:fire_arrow",
            "irons_spellbooks:fire_breath",
            "irons_spellbooks:fireball",
            "irons_spellbooks:firebolt",
            "irons_spellbooks:flaming_barrage",
            "irons_spellbooks:flaming_strike",
            "irons_spellbooks:heat_surge",
            "irons_spellbooks:magma_bomb",
            "irons_spellbooks:raise_hell",
            "irons_spellbooks:scorch",
            "irons_spellbooks:wall_of_fire",
            "gametechbcs_spellbooks:flames_reborn",
            "apprenticecodex:catch_flame",
            "apprenticecodex:combustion_jet",
            "apprenticecodex:thermal_process",
            "apprenticecodex:thermal_slice",
            "gametechbcs_spellbooks:meteor_storm"
    );
    private static final Set<String> CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST = Set.of(
            "apprenticecodex:thermal_slice",
            "gametechbcs_spellbooks:flames_reborn"
    );
    private static final Set<String> GRIEFING_DEPENDENT_DURABILITY_COST = Set.of(
            "irons_spellbooks:fireball",
            "irons_spellbooks:fire_arrow",
            "gametechbcs_spellbooks:meteor_storm"
    );

    public static final TagKey<Item> SOUL_FLAME_CONVERTER = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "soul_flame_converter")
    );
    public static SpinAttackType SOUL_FIRE_SPIN_ATTACK = new SpinAttackType(
            ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "textures/soul_fire/" + SpinAttackType.FIRE.textureId().getNamespace() + "/"
                    + SpinAttackType.FIRE.textureId().getPath().substring("textures/".length())), SpinAttackType.FIRE.fullbright());

    private SoulConversionHelpers() {}

    public static void interuptFireMagic(ServerPlayer player) {
        if (isCastingConvertableFireMagic(MagicData.getPlayerMagicData(player))) {
            Utils.serverSideCancelCast(player);
        }
    }

    private static boolean isCastingConvertableFireMagic(MagicData data) {
        return data.isCasting() && canConvertFireMagic(data.getCastingSpell().getSpell());
    }

    public static boolean canConvertFireMagic(AbstractSpell spell) {
        if (!SFSServerConfig.SPEC.isLoaded()) {
            return false;
        }
        String id = spell.getSpellResource().toString();
        return CONVERTABLE_FIRE_MAGIC.contains(id)
                && !SFSServerConfig.CONVERTABLE_FIRE_MAGIC_BLACKLIST.get().contains(id);
    }

    private static boolean convertsWithoutDurabilityCost(String spellId) {
        return CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST.contains(spellId)
                || SFSServerConfig.CONVERTABLE_FIRE_MAGIC_WITHOUT_DURABILITY_COST_WHITELIST.get().contains(spellId)
                || (GRIEFING_DEPENDENT_DURABILITY_COST.contains(spellId) && !ServerConfigs.SPELL_GREIFING.get());
    }

    public static void consumeConverterDurability(ServerLevel level, LivingEntity caster, SlotResult converter, AbstractSpell spell) {
        if (!SFSServerConfig.CONSUME_CONVERTER_DURABILITY.get()
                || convertsWithoutDurabilityCost(spell.getSpellResource().toString())
                || (caster instanceof Player player && player.hasInfiniteMaterials())) {
            return;
        }
        converter.stack().hurtAndBreak(1, level, caster,
                item -> CuriosApi.broadcastCurioBreakEvent(converter.slotContext()));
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

    /** Records a replacement only after it was admitted to this server level. */
    public static void recordEntityConversion(ServerLevel level, Entity original, Entity converted) {
        level.getData(SFSRegistries.CONVERTED_ENTITIES).put(original.getUUID(), converted);
    }

    /** Looks up a live replacement in the same level using the original UUID. */
    public static Optional<Entity> findConvertedEntity(ServerLevel level, UUID originalId) {
        return level.getExistingData(SFSRegistries.CONVERTED_ENTITIES)
                .map(entities -> entities.get(originalId))
                .filter(entity -> !entity.isRemoved());
    }

    public static void onEntityLeaveLevel(EntityLeaveLevelEvent event) {
        if (event.getLevel() instanceof ServerLevel level && event.getEntity() instanceof IEntityInheritor) {
            level.getExistingData(SFSRegistries.CONVERTED_ENTITIES)
                    .ifPresent(entities -> entities.values().removeIf(entity -> entity == event.getEntity()));
        }
    }

    public static ParticleOptions convertOrRemain(ParticleOptions options){
        return SFSFlag.shouldConvert()? SFSParticles.convert(options): options;
    }

    public static void onChangeCurios(CurioChangeEvent event){
        boolean changedConverter = event.getFrom().is(SOUL_FLAME_CONVERTER) || event.getTo().is(SOUL_FLAME_CONVERTER);

        if (changedConverter && findSoulFlameConverter(event.getEntity()).isEmpty() && event.getEntity() instanceof ServerPlayer player) interuptFireMagic(player);
    }
}
