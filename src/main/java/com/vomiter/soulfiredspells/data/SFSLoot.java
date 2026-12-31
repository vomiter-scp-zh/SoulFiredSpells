package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.loot.AddTableLootModifier;
import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.Deserializers;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

final class SFSLoot {
    private static final ResourceLocation AMBER = SFSData.id("injected/soul_flame_amber");

    private SFSLoot() {}

    static final class AmberTable implements DataProvider {
        private final PackOutput.PathProvider paths;

        AmberTable(PackOutput output) {
            this.paths = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_tables");
        }

        @Override
        public CompletableFuture<?> run(CachedOutput output) {
            var table = LootTable.lootTable()
                    .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(SFSItems.SOUL_FLAME_AMBER.get())))
                    .build();
            // Leave the injected table without its own random-sequence ID.
            return DataProvider.saveStable(output,
                    Deserializers.createLootTableSerializer().create().toJsonTree(table),
                    paths.json(AMBER));
        }

        @Override
        public String getName() {
            return "SFS injected amber loot table";
        }
    }

    static final class AmberModifiers extends GlobalLootModifierProvider {
        AmberModifiers(PackOutput output) {
            super(output, SoulFiredSpells.MODID);
        }

        @Override
        protected void start() {
            injectAmber("nether_burial", "chests/battleground/burial_loot", 0.25F);
            injectAmber("pyromancer_tower", "chests/pyromancer_tower/burnt_chest", 0.1F);
            injectAmber("citadel_trial", "chests/citadel/spawner_reward", 0.1F);
        }

        private void injectAmber(String name, String target, float chance) {
            add("amber/" + name, new AddTableLootModifier(new LootItemCondition[]{
                    new LootTableIdCondition.Builder(new ResourceLocation("irons_spellbooks", target)).build(),
                    LootItemRandomChanceCondition.randomChance(chance).build()
            }, AMBER));
        }
    }
}
