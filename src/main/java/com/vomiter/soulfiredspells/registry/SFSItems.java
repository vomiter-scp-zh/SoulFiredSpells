package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SFSItems {
    private static final int CONVERTER_DURABILITY = 256;
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SoulFiredSpells.MODID);

    public static final DeferredItem<Item> EMPTY_SOUL_FLAME_AMBER =
            ITEMS.registerSimpleItem("empty_soul_flame_amber");
    public static final DeferredItem<Item> SOUL_FLAME_AMBER =
            ITEMS.registerSimpleItem("soul_flame_amber");
    public static final DeferredItem<Item> SOUL_FLAME_NECKLACE =
            ITEMS.registerSimpleItem("soul_flame_necklace", new Item.Properties().durability(CONVERTER_DURABILITY));
    public static final DeferredItem<Item> SOUL_FLAME_RING =
            ITEMS.registerSimpleItem("soul_flame_ring", new Item.Properties().durability(CONVERTER_DURABILITY));

    private SFSItems() {}

    static void register(IEventBus bus) {
        ITEMS.register(bus);
        bus.addListener(SFSItems::addCreativeItems);
    }

    private static void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
            event.accept(EMPTY_SOUL_FLAME_AMBER.get());
            event.accept(SOUL_FLAME_AMBER.get());
            event.accept(SOUL_FLAME_NECKLACE.get());
            event.accept(SOUL_FLAME_RING.get());
        }
    }
}
