package com.vomiter.soulfiredspells.common.conversion;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.entity.IEntityInheritor;
import com.vomiter.soulfiredspells.common.entity.SoulFireField;
import com.vomiter.soulfiredspells.config.SFSServerConfig;
import com.vomiter.soulfiredspells.registry.SFSEntities;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import com.vomiter.soulfiredspells.registry.SFSRegistries;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.damage.ISSDamageTypes;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import io.redspace.ironsspellbooks.player.SpinAttackType;
import it.crystalnest.soul_fire_d.api.FireManager;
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
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;

public final class SoulConversionHelpers {
    private static final Set<String> CONVERTIBLE_FIRE_MAGIC = new HashSet<>(Set.of(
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
    ));

    public static final TagKey<Item> SOUL_FLAME_CONVERTER = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "soul_flame_converter")
    );
    public static SpinAttackType SOUL_FIRE_SPIN_ATTACK = new SpinAttackType(
            ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "textures/soul_fire/" + SpinAttackType.FIRE.textureId().getNamespace() + "/"
                    + SpinAttackType.FIRE.textureId().getPath().substring("textures/".length())), SpinAttackType.FIRE.fullbright());

    private SoulConversionHelpers() {}

    public static void addConvertibleSpells(String... spellIds) {
        Collections.addAll(CONVERTIBLE_FIRE_MAGIC, spellIds);
    }

    public static void interruptFireMagic(ServerPlayer player) {
        if (isCastingConvertibleFireMagic(MagicData.getPlayerMagicData(player))) {
            Utils.serverSideCancelCast(player);
        }
    }

    private static boolean isCastingConvertibleFireMagic(MagicData data) {
        return data.isCasting() && canConvertFireMagic(data.getCastingSpell().getSpell());
    }

    public static boolean canConvertFireMagic(AbstractSpell spell) {
        if (!SFSServerConfig.SPEC.isLoaded()) {
            return false;
        }
        String id = spell.getSpellResource().toString();
        return CONVERTIBLE_FIRE_MAGIC.contains(id)
                && !SFSServerConfig.CONVERTIBLE_FIRE_MAGIC_BLACKLIST.get().contains(id);
    }

    public static void onSoulSpellDamage(LivingHurtEvent event) {
        var source = event.getSource();
        boolean soulSpell = source instanceof SpellDamageSource spellDamage
                && spellDamage.spell().getSchoolType() == SchoolRegistry.FIRE.get()
                && spellDamage instanceof ISpellDamageTypeWithFireType fireType
                && FireManager.SOUL_FIRE_TYPE.equals(fireType.sfs$getFireType());
        boolean soulField = source.is(ISSDamageTypes.FIRE_FIELD)
                && source.getDirectEntity() instanceof SoulFireField;
        if (soulSpell || soulField) {
            event.setAmount((float) (event.getAmount() * SFSServerConfig.SOUL_FIRE_DAMAGE_MULTIPLIER.get()));
        }
    }

    /** Finds the first equipped converter, in Curios' native search order. */
    public static Optional<SlotResult> findSoulFlameConverter(LivingEntity entity) {
        return findSoulFlameConverter(entity, stack -> !stack.isEmpty());
    }

    /** Finds the first equipped converter that also passes the caller's stack filter. */
    public static Optional<SlotResult> findSoulFlameConverter(LivingEntity entity, Predicate<ItemStack> filter) {
        return CuriosApi.getCuriosInventory(entity)
                .resolve()
                .flatMap(inventory -> inventory.findFirstCurio(stack -> stack.is(SOUL_FLAME_CONVERTER) && filter.test(stack)));
    }

    public static Entity convertOrRemain(Entity originalEntity){
        return SFSFlag.shouldConvert()? SFSEntities.convert(originalEntity): originalEntity;
    }

    /** Records a replacement only after it was admitted to this server level. */
    public static void recordEntityConversion(ServerLevel level, Entity original, Entity converted) {
        level.getCapability(SFSRegistries.CONVERTED_ENTITIES)
                .ifPresent(data -> data.entities().put(original.getUUID(), converted));
    }

    /** Looks up a live replacement in the same level using the original UUID. */
    public static Optional<Entity> findConvertedEntity(ServerLevel level, UUID originalId) {
        return level.getCapability(SFSRegistries.CONVERTED_ENTITIES).resolve()
                .map(data -> data.entities().get(originalId))
                .filter(entity -> !entity.isRemoved());
    }

    public static void onEntityLeaveLevel(EntityLeaveLevelEvent event) {
        if (event.getLevel() instanceof ServerLevel level && event.getEntity() instanceof IEntityInheritor) {
            level.getCapability(SFSRegistries.CONVERTED_ENTITIES)
                    .ifPresent(data -> data.entities().values().removeIf(entity -> entity == event.getEntity()));
        }
    }

    public static ParticleOptions convertOrRemain(ParticleOptions options){
        return SFSFlag.shouldConvert()? SFSParticles.convert(options): options;
    }

    public static void onChangeCurios(CurioChangeEvent event){
        boolean changedConverter = event.getFrom().is(SOUL_FLAME_CONVERTER) || event.getTo().is(SOUL_FLAME_CONVERTER);

        if (changedConverter && findSoulFlameConverter(event.getEntity()).isEmpty() && event.getEntity() instanceof ServerPlayer player) interruptFireMagic(player);
    }
}
