package com.vomiter.soulfiredspells.mixin.compat;

import com.ironsspellbullet.event.ActiveSpellEntityManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.vomiter.soulfiredspells.common.conversion.SFSFlag;
import com.vomiter.soulfiredspells.registry.SFSParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

//This is an ugly class. Let's confine ugly things with ugly things.
@Mixin(ActiveSpellEntityManager.class)
public class ActiveSpellEntityManagerMixin {
    @Unique
    private static final Set<Object> CONVERTED_QUE_OBJ = Collections.newSetFromMap(new WeakHashMap<>());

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

    @WrapOperation(method = "onPlayerTick", at = @At(value = "INVOKE", target = "Ljava/util/concurrent/CopyOnWriteArrayList;remove(Ljava/lang/Object;)Z"))
    private static boolean sfs$removeMarked(CopyOnWriteArrayList<?> instance, Object o, Operation<Boolean> original){
        CONVERTED_QUE_OBJ.remove(o);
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
            ServerLevel instance, Entity entity, Operation<Boolean> original, @Local(name = "burst") ActiveSpellEntityManager.BlazeStormBurst burst) {

        try (var ignored = SFSFlag.enter(CONVERTED_QUE_OBJ.contains(burst))) {
            return original.call(instance, entity);
        }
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
            ServerLevel instance, ParticleOptions type, double posX, double posY, double posZ, int particleCount, double xOffset, double yOffset, double zOffset, double speed, Operation<Integer> original, @Local(name = "burst") ActiveSpellEntityManager.BlazeStormBurst burst) {
        ParticleOptions particles = CONVERTED_QUE_OBJ.contains(burst) ? SFSParticles.convert(type) : type;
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
            @Local(name = "burst") ActiveSpellEntityManager.FlamingBarrageBurst burst) {
        try (var ignored = SFSFlag.enter(CONVERTED_QUE_OBJ.contains(burst))) {
            return original.call(level, entity);
        }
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
            ServerLevel instance, ParticleOptions type, double posX, double posY, double posZ, int particleCount, double xOffset, double yOffset, double zOffset, double speed, Operation<Integer> original, @Local(name = "burst") ActiveSpellEntityManager.FlamingBarrageBurst burst) {
        ParticleOptions particles = CONVERTED_QUE_OBJ.contains(burst) ? SFSParticles.convert(type) : type;
        return original.call(instance, particles, posX, posY, posZ, particleCount, xOffset, yOffset, zOffset, speed);
    }


}
