package com.vomiter.soulfiredspells.registry;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.recipe.SoulFlameExtractionRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class SFSRecipeSerializers {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, SoulFiredSpells.MODID);

    public static final RegistryObject<SimpleCraftingRecipeSerializer<SoulFlameExtractionRecipe>>
            SOUL_FLAME_EXTRACTION = SERIALIZERS.register(
                    "soul_flame_extraction", () -> new SimpleCraftingRecipeSerializer<>(SoulFlameExtractionRecipe::new));

    private SFSRecipeSerializers() {}

    static void register(IEventBus bus) {
        SERIALIZERS.register(bus);
    }
}
