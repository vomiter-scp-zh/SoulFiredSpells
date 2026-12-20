package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.block.SorcerySoulFire;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SFSBlocks {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SoulFiredSpells.MODID);

    public static final DeferredBlock<SorcerySoulFire> SORCERY_SOUL_FIRE = BLOCKS.registerBlock(
            "sorcery_soul_fire", SorcerySoulFire::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_FIRE).randomTicks());

    private SFSBlocks() {}

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
