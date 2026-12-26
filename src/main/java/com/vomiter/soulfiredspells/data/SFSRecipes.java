package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.common.recipe.SoulFlameExtractionRecipe;
import com.vomiter.soulfiredspells.registry.SFSItems;
import com.vomiter.soulfiredspells.registry.SFSRecipeSerializers;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

final class SFSRecipes extends RecipeProvider {
    SFSRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, lookup);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        var amber = SFSItems.SOUL_FLAME_AMBER.get();
        var jewelry = Map.of('a', Ingredient.of(amber), 'n', Ingredient.of(Items.GOLD_NUGGET), 'm', Ingredient.of(ItemRegistry.MITHRIL_SCRAP.get()));
        shaped(output, SFSItems.EMPTY_SOUL_FLAME_AMBER, CraftingBookCategory.MISC,
                Items.MAGMA_CREAM, "has_magma_cream",
                Map.of('M', Ingredient.of(Items.MAGMA_CREAM), 'S', Ingredient.of(Items.SOUL_SAND)),
                "MMM", "MSM", "MMM");
        shaped(output, SFSItems.SOUL_FLAME_NECKLACE, CraftingBookCategory.EQUIPMENT,
                amber, "has_soul_flame_amber", jewelry, "n n", "nmn", " a ");
        shaped(output, SFSItems.SOUL_FLAME_RING, CraftingBookCategory.EQUIPMENT,
                amber, "has_soul_flame_amber", jewelry, "an ", "nmn", " n ");

        output.accept(SFSRecipeSerializers.SOUL_FLAME_EXTRACTION.getId(),
                new SoulFlameExtractionRecipe(CraftingBookCategory.MISC), null);
    }

    private static void shaped(RecipeOutput output, DeferredItem<Item> result, CraftingBookCategory category,
                               Item unlockItem, String criterion, Map<Character, Ingredient> keys, String... pattern) {
        var id = result.getId();
        var recipe = new ShapedRecipe("", category, ShapedRecipePattern.of(keys, pattern), result.toStack());
        var advancement = output.advancement()
                .addCriterion(criterion, has(unlockItem))
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .requirements(AdvancementRequirements.Strategy.OR)
                .rewards(AdvancementRewards.Builder.recipe(id))
                .build(id.withPrefix("recipes/" + category.getSerializedName() + "/"));
        output.accept(id, recipe, advancement);
    }
}
