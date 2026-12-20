package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;

import com.vomiter.soulfiredspells.common.entity.*;
import io.redspace.ironsspellbooks.entity.spells.FireEruptionAoe;
import io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowProjectile;
import io.redspace.ironsspellbooks.entity.spells.fire_breath.FireBreathProjectile;
import io.redspace.ironsspellbooks.entity.spells.fireball.MagicFireball;
import io.redspace.ironsspellbooks.entity.spells.fireball.SmallMagicFireball;
import io.redspace.ironsspellbooks.entity.spells.firebolt.FireboltProjectile;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireBomb;
import io.redspace.ironsspellbooks.entity.spells.magma_ball.FireField;
import io.redspace.ironsspellbooks.entity.spells.wall_of_fire.WallOfFireEntity;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SFSEntities {
    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, SoulFiredSpells.MODID);
    private static final Map<Supplier<? extends EntityType<?>>, Supplier<? extends EntityType<?>>> TYPES_BY_ORIGINAL = new LinkedHashMap<>();

    public static final DeferredHolder<EntityType<?>, EntityType<FireboltProjectile>> SOUL_FIREBOLT =
            add("firebolt", EntityRegistry.FIREBOLT_PROJECTILE, SoulFireBoltProjectile::new, .5F, .5F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<FireArrowProjectile>> SOUL_FIRE_ARROW =
            add("fire_arrow", EntityRegistry.FIRE_ARROW_PROJECTILE, SoulFireArrowProjectile::new, .8F, .8F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<SmallMagicFireball>> SOUL_SMALL_FIREBALL =
            add("small_fireball", EntityRegistry.SMALL_FIREBALL_PROJECTILE, SoulSmallMagicFireBall::new, .5F, .5F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<MagicFireball>> SOUL_FIREBALL =
            add("fireball", EntityRegistry.MAGIC_FIREBALL, SoulMagicFireBall::new, 1, 1, 4);

    public static final DeferredHolder<EntityType<?>, EntityType<FireBreathProjectile>> SOUL_FIRE_BREATH =
            add("fire_breath", EntityRegistry.FIRE_BREATH_PROJECTILE, SoulFireBreathProjectile::new, 1, 1, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<FireBomb>> SOUL_MAGMA_BALL =
            add("magma_ball", EntityRegistry.FIRE_BOMB, SoulFireBomb::new, .75F, .75F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<FireField>> SOUL_FIRE_FIELD =
            add("fire_field", EntityRegistry.FIRE_FIELD, SoulFireField::new, 4, 1.2F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<FireEruptionAoe>> SOUL_FIRE_ERUPTION =
            add("fire_eruption", EntityRegistry.FIRE_ERUPTION_AOE, SoulFireEruptionAOE::new, 4, .8F, 64);

    public static final DeferredHolder<EntityType<?>, EntityType<WallOfFireEntity>> SOUL_WALL_OF_FIRE =
            add("wall_of_fire", EntityRegistry.WALL_OF_FIRE_ENTITY, SoulWallOfFireEntity::new, 10, 1, 64);

    private SFSEntities() {}

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> add(String originalPath, Supplier<EntityType<T>> original,
            EntityType.EntityFactory<T> factory, float width, float height, int tracking) {
        String path = "soul_" + originalPath;
        var soul = TYPES.register(path, () ->
                EntityType.Builder.of(factory, MobCategory.MISC).sized(width, height)
                        .clientTrackingRange(tracking).build(SoulFiredSpells.MODID + ":" + path));
        TYPES_BY_ORIGINAL.put(original, soul);
        return soul;
    }

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }

    public static Map<EntityType<?>, EntityType<?>> originalToSoulTypes() {
        Map<EntityType<?>, EntityType<?>> result = new HashMap<>();
        TYPES_BY_ORIGINAL.forEach((original, soul) -> result.put(original.get(), soul.get()));
        return Map.copyOf(result);
    }

    public static EntityType<?> convert(EntityType<?> type) {
        return Resolved.TYPES.getOrDefault(type, type);
    }

    public static Entity convert(Entity originalEntity) {
        var type = originalEntity.getType();
        var convertedType = convert(type);

        if (convertedType == type) {
            return originalEntity;
        }

        var convertedEntity = convertedType.create(originalEntity.level());
        if (convertedEntity == null) {
            return originalEntity;
        }

        if (convertedEntity instanceof IEntityInheritor inheritor) {
            inheritor.inherit(originalEntity);
        }

        return convertedEntity;
    }

    private static final class Resolved {
        private static final Map<EntityType<?>, EntityType<?>> TYPES = originalToSoulTypes();
    }
}
