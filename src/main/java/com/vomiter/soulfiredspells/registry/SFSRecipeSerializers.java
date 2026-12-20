package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.recipe.SoulFlameExtractionRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class SFSRecipeSerializers {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, SoulFiredSpells.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<SoulFlameExtractionRecipe>>
            SOUL_FLAME_EXTRACTION = SERIALIZERS.register(
                    "soul_flame_extraction", () -> new SimpleCraftingRecipeSerializer<>(SoulFlameExtractionRecipe::new));

    private SFSRecipeSerializers() {}

    static void register(IEventBus bus) {
        SERIALIZERS.register(bus);
    }
}
