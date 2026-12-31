package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.item.EmptySoulFlameAmberItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class SFSItems {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SoulFiredSpells.MODID);

    public static final RegistryObject<Item> EMPTY_SOUL_FLAME_AMBER =
            ITEMS.register("empty_soul_flame_amber", () -> new EmptySoulFlameAmberItem(new Item.Properties()));
    public static final RegistryObject<Item> SOUL_FLAME_AMBER =
            ITEMS.register("soul_flame_amber", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SOUL_FLAME_NECKLACE =
            ITEMS.register("soul_flame_necklace", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SOUL_FLAME_RING =
            ITEMS.register("soul_flame_ring", () -> new Item(new Item.Properties().stacksTo(1)));

    private SFSItems() {}

    static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
