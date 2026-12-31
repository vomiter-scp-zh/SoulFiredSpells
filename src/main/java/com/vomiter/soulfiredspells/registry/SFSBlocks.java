package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.block.SorcerySoulFire;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class SFSBlocks {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, SoulFiredSpells.MODID);

    public static final RegistryObject<SorcerySoulFire> SORCERY_SOUL_FIRE = BLOCKS.register(
            "sorcery_soul_fire", () -> new SorcerySoulFire(
                    BlockBehaviour.Properties.copy(Blocks.SOUL_FIRE).randomTicks()));

    private SFSBlocks() {}

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
