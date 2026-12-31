package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class SFSCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoulFiredSpells.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.soulfiredspells"))
            .icon(() -> new ItemStack(SFSItems.SOUL_FLAME_RING.get()))
            .displayItems((parameters, output) -> {
                output.accept(SFSItems.EMPTY_SOUL_FLAME_AMBER.get());
                output.accept(SFSItems.SOUL_FLAME_AMBER.get());
                output.accept(SFSItems.SOUL_FLAME_NECKLACE.get());
                output.accept(SFSItems.SOUL_FLAME_RING.get());
            })
            .build());

    private SFSCreativeTabs() {}

    static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
