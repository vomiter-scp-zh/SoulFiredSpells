package com.vomiter.soulfiredspells.registry;

import com.mojang.serialization.Codec;
import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.loot.AddTableLootModifier;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class SFSLootModifiers {
    private static final DeferredRegister<Codec<? extends IGlobalLootModifier>> MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, SoulFiredSpells.MODID);

    public static final RegistryObject<Codec<AddTableLootModifier>> ADD_TABLE =
            MODIFIERS.register("add_table", () -> AddTableLootModifier.CODEC);

    private SFSLootModifiers() {}

    static void register(IEventBus bus) {
        MODIFIERS.register(bus);
    }
}
