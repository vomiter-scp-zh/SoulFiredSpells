package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.registry.SFSItems;
import com.vomiter.soulfiredspells.registry.SFSRecipeSerializers;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;
import java.util.function.Consumer;

final class SFSRecipes extends RecipeProvider {
    SFSRecipes(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> output) {
        var amber = SFSItems.SOUL_FLAME_AMBER.get();
        var jewelry = Map.of('a', Ingredient.of(amber), 'n', Ingredient.of(Items.GOLD_NUGGET), 'm', Ingredient.of(ItemRegistry.MITHRIL_SCRAP.get()));
        shaped(output, SFSItems.EMPTY_SOUL_FLAME_AMBER, RecipeCategory.MISC,
                Items.MAGMA_CREAM, "has_magma_cream",
                Map.of('M', Ingredient.of(Items.MAGMA_CREAM), 'S', Ingredient.of(Items.SOUL_SAND)),
                "MMM", "MSM", "MMM");
        shaped(output, SFSItems.SOUL_FLAME_NECKLACE, RecipeCategory.COMBAT,
                amber, "has_soul_flame_amber", jewelry, "n n", "nmn", " a ");
        shaped(output, SFSItems.SOUL_FLAME_RING, RecipeCategory.COMBAT,
                amber, "has_soul_flame_amber", jewelry, "an ", "nmn", " n ");

        SpecialRecipeBuilder.special(SFSRecipeSerializers.SOUL_FLAME_EXTRACTION.get())
                .save(output, SFSRecipeSerializers.SOUL_FLAME_EXTRACTION.getId().toString());
    }

    private static void shaped(Consumer<FinishedRecipe> output, RegistryObject<Item> result, RecipeCategory category,
                               Item unlockItem, String criterion, Map<Character, Ingredient> keys, String... pattern) {
        var builder = ShapedRecipeBuilder.shaped(category, result.get());
        keys.forEach(builder::define);
        for (String row : pattern) {
            builder.pattern(row);
        }
        builder.unlockedBy(criterion, has(unlockItem)).save(output, result.getId());
    }
}
