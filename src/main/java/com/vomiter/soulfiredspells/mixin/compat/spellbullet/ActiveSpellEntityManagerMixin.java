package com.vomiter.soulfiredspells.mixin.compat.spellbullet;

import com.ironsspellbullet.event.ActiveSpellEntityManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

//This is an ugly class. Let's confine ugly things with ugly things.
@Mixin(ActiveSpellEntityManager.class)
public class ActiveSpellEntityManagerMixin {
    @Unique
    private static final Set<Object> CONVERTED_QUE_OBJ = Collections.newSetFromMap(new WeakHashMap<>());
    @Unique
    private static final Map<ActiveSpellEntityManager.MeteorStormZone, Map.Entry<LivingEntity, AbstractSpell>>
            SFS_METEOR_CASTS = new WeakHashMap<>();

    @WrapOperation(
            method = {"lambda$queueBlazeStormBurst$1", "lambda$queueFlamingBarrageBurst$3"},
            at = @At(value = "INVOKE",
                    target = "Ljava/util/concurrent/CopyOnWriteArrayList;add(Ljava/lang/Object;)Z")
    )
    private static boolean sfs$markFireBurst(
            CopyOnWriteArrayList<?> queue, Object burst, Operation<Boolean> original) {
        boolean added = original.call(queue, burst);
        if (added && SFSFlag.shouldConvert()) {
            CONVERTED_QUE_OBJ.add(burst);
        }
        return added;
    }

    @WrapOperation(method = {"onPlayerTick", "onLevelTick"}, at = @At(value = "INVOKE", target = "Ljava/util/concurrent/CopyOnWriteArrayList;remove(Ljava/lang/Object;)Z"))
    private static boolean sfs$removeMarked(CopyOnWriteArrayList<?> instance, Object o, Operation<Boolean> original){
        CONVERTED_QUE_OBJ.remove(o);
        SFS_METEOR_CASTS.remove(o);
        return original.call(instance, o);
    }

    @WrapOperation(
            method = "onPlayerTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$BlazeStormBurst;ticksUntilNext:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$BlazeStormBurst;remainingFireballs:I")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z")
    )
    private boolean sfs$spawnBlazeStormFireball(
            ServerLevel level, Entity entity, Operation<Boolean> original,
            @Local(name = "burst") ActiveSpellEntityManager.BlazeStormBurst burst,
            @Share("sfsBlazeShot") LocalBooleanRef converted) {
        return sfs$spawnBurstShot(level, entity, original, burst, SpellRegistry.BLAZE_STORM_SPELL.get(), converted);
    }

    @WrapOperation(
            method = "onPlayerTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$BlazeStormBurst;ticksUntilNext:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$BlazeStormBurst;remainingFireballs:I")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I")
    )
    private static int sfs$spawnBlazeStormFireParticle(
            ServerLevel instance, ParticleOptions type, double posX, double posY, double posZ, int particleCount, double xOffset, double yOffset, double zOffset, double speed, Operation<Integer> original,
            @Share("sfsBlazeShot") LocalBooleanRef converted) {
        ParticleOptions particles = converted.get() ? SFSParticles.convert(type) : type;
        return original.call(instance, particles, posX, posY, posZ, particleCount, xOffset, yOffset, zOffset, speed);
    }

    @WrapOperation(
            method = "onPlayerTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$FlamingBarrageBurst;ticksUntilNext:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$FlamingBarrageBurst;remainingFireballs:I")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z")
    )
    private boolean sfs$spawnBarrageFireball(
            ServerLevel level, Entity entity, Operation<Boolean> original,
            @Local(name = "burst") ActiveSpellEntityManager.FlamingBarrageBurst burst,
            @Share("sfsBarrageShot") LocalBooleanRef converted) {
        return sfs$spawnBurstShot(level, entity, original, burst, SpellRegistry.FLAMING_BARRAGE_SPELL.get(), converted);
    }

    @WrapOperation(
            method = "onPlayerTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$FlamingBarrageBurst;ticksUntilNext:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$FlamingBarrageBurst;remainingFireballs:I")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I")
    )
    private int sfs$spawnBarrageFireParticles(
            ServerLevel instance, ParticleOptions type, double posX, double posY, double posZ, int particleCount, double xOffset, double yOffset, double zOffset, double speed, Operation<Integer> original,
            @Share("sfsBarrageShot") LocalBooleanRef converted) {
        ParticleOptions particles = converted.get() ? SFSParticles.convert(type) : type;
        return original.call(instance, particles, posX, posY, posZ, particleCount, xOffset, yOffset, zOffset, speed);
    }

    @Unique
    private static boolean sfs$spawnBurstShot(
            ServerLevel level, Entity entity, Operation<Boolean> original, Object burst,
            AbstractSpell spell, LocalBooleanRef converted) {
        LivingEntity caster = ((Projectile) entity).getOwner() instanceof LivingEntity living ? living : null;
        Optional<SlotResult> converter = sfs$queuedConverter(level, CONVERTED_QUE_OBJ.contains(burst), caster, spell);
        converted.set(converter.isPresent());
        boolean added;
        try (var ignored = SFSFlag.enter(converted.get())) {
            added = original.call(level, entity);
        }
        if (added) {
            converter.ifPresent(slot -> SoulConversionHelpers.consumeConverterDurability(level, caster, slot, spell));
        }
        return added;
    }

    @Unique
    private static Optional<SlotResult> sfs$queuedConverter(ServerLevel level, boolean marked, LivingEntity caster, AbstractSpell spell) {
        return marked && caster != null && caster.isAlive() && caster.level() == level
                && SoulConversionHelpers.canConvertFireMagic(spell)
                ? SoulConversionHelpers.findSoulFlameConverter(caster)
                : Optional.empty();
    }

    @WrapOperation(method = "queueMeteorStormZone(Lnet/minecraft/server/level/ServerLevel;"
            + "Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;"
            + "Lnet/minecraft/world/phys/Vec3;FIIDLio/redspace/ironsspellbooks/api/spells/AbstractSpell;)V", at = @At(value = "INVOKE",
            target = "Ljava/util/concurrent/CopyOnWriteArrayList;iterator()Ljava/util/Iterator;"))
    private static Iterator<ActiveSpellEntityManager.MeteorStormZone> sfs$compatibleMeteorZones(
            CopyOnWriteArrayList<ActiveSpellEntityManager.MeteorStormZone> zones,
            Operation<Iterator<ActiveSpellEntityManager.MeteorStormZone>> original,
            @Local(argsOnly = true, ordinal = 0) LivingEntity shooter,
            @Local(argsOnly = true) AbstractSpell spell) {
        boolean soul = SFSFlag.shouldConvert();
        // Spell Bullet keeps the original owner when merging; soul zones only merge with the same caster's soul zones.
        return zones.stream().filter(zone -> {
            var cast = SFS_METEOR_CASTS.get(zone);
            return soul ? cast != null && cast.getKey() == shooter && cast.getValue() == spell : cast == null;
        }).iterator();
    }

    @WrapOperation(method = "queueMeteorStormZone(Lnet/minecraft/server/level/ServerLevel;"
            + "Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;"
            + "Lnet/minecraft/world/phys/Vec3;FIIDLio/redspace/ironsspellbooks/api/spells/AbstractSpell;)V", at = @At(value = "INVOKE",
            target = "Ljava/util/concurrent/CopyOnWriteArrayList;add(Ljava/lang/Object;)Z"))
    private static boolean sfs$markMeteorZone(
            CopyOnWriteArrayList<?> zones, Object zone, Operation<Boolean> original,
            @Local(argsOnly = true, ordinal = 0) LivingEntity shooter,
            @Local(argsOnly = true) AbstractSpell spell) {
        boolean added = original.call(zones, zone);
        if (added && SFSFlag.shouldConvert() && shooter != null) {
            SFS_METEOR_CASTS.put((ActiveSpellEntityManager.MeteorStormZone) zone, Map.entry(shooter, spell));
        }
        return added;
    }

    @WrapOperation(method = "onLevelTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$MeteorStormZone;remainingTicks:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$MeteorStormZone;ticksUntilNextWave:I")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"))
    private int sfs$spawnMeteorAmbient(
            ServerLevel level, ParticleOptions type, double x, double y, double z, int count,
            double offsetX, double offsetY, double offsetZ, double speed, Operation<Integer> original,
            @Local(name = "mz") ActiveSpellEntityManager.MeteorStormZone zone) {
        var cast = SFS_METEOR_CASTS.get(zone);
        boolean convert = cast != null && sfs$queuedConverter(level, true, cast.getKey(), cast.getValue()).isPresent();
        return original.call(level, convert ? SFSParticles.convert(type) : type,
                x, y, z, count, offsetX, offsetY, offsetZ, speed);
    }

    @WrapOperation(method = "onLevelTick",
            slice = @Slice(
                    from = @At(value = "FIELD", opcode = Opcodes.PUTFIELD, ordinal = 1,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager$MeteorStormZone;ticksUntilNextWave:I"),
                    to = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, ordinal = 0,
                            target = "Lcom/ironsspellbullet/event/ActiveSpellEntityManager;ACTIVE_AERIAL_ASSAULTS:Ljava/util/concurrent/CopyOnWriteArrayList;")
            ),
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private boolean sfs$spawnMeteor(
            ServerLevel level, Entity entity, Operation<Boolean> original,
            @Local(name = "mz") ActiveSpellEntityManager.MeteorStormZone zone,
            @Local(name = "m") int meteorIndex, @Share("sfsMeteorWave") LocalBooleanRef converted) {
        if (meteorIndex == 0) {
            var cast = SFS_METEOR_CASTS.get(zone);
            var converter = cast == null ? Optional.<SlotResult>empty()
                    : sfs$queuedConverter(level, true, cast.getKey(), cast.getValue());
            converted.set(converter.isPresent());
            if (converter.isPresent()) {
                SoulConversionHelpers.consumeConverterDurability(level, cast.getKey(), converter.get(), cast.getValue());
            }
        }
        try (var ignored = SFSFlag.enter(converted.get())) {
            return original.call(level, entity);
        }
    }
}
