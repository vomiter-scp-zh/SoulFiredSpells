package com.vomiter.soulfiredspells.compat.jei;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.common.recipe.SoulFlameExtractionRecipe;
import com.vomiter.soulfiredspells.registry.SFSItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.ICraftingGridHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.extensions.vanilla.crafting.ICraftingCategoryExtension;
import mezz.jei.api.registration.IVanillaCategoryExtensionRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@JeiPlugin
public final class SFSJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(SoulFiredSpells.MODID, "jei");
    }

    @Override
    public void registerVanillaCategoryExtensions(IVanillaCategoryExtensionRegistration registration) {
        registration.getCraftingCategory().addCategoryExtension(SoulFlameExtractionRecipe.class, ExtractionExtension::new);
    }

    private static final class ExtractionExtension implements ICraftingCategoryExtension {
        private final SoulFlameExtractionRecipe recipe;

        private ExtractionExtension(SoulFlameExtractionRecipe recipe) {
            this.recipe = recipe;
        }

        @Override
        public ResourceLocation getRegistryName() {
            return recipe.getId();
        }

        @Override
        public void setRecipe(IRecipeLayoutBuilder builder, ICraftingGridHelper grid, IFocusGroup focuses) {
            var level = Minecraft.getInstance().level;
            var amber = new ItemStack(SFSItems.EMPTY_SOUL_FLAME_AMBER.get());
            List<ItemStack> sources = new ArrayList<>();
            List<Enchantment> enchantments = List.of(
                            SoulFlameExtractionRecipe.SOUL_FIRE_ASPECT, SoulFlameExtractionRecipe.SOUL_FLAME)
                    .stream()
                    .map(key -> ForgeRegistries.ENCHANTMENTS.getValue(key.location()))
                    .filter(Objects::nonNull)
                    .toList();

            for (Enchantment enchantment : enchantments) {
                List<ItemStack> items = new ArrayList<>();
                items.add(new ItemStack(Items.ENCHANTED_BOOK));
                ForgeRegistries.ITEMS.getValues().stream()
                        .filter(item -> ForgeRegistries.ITEMS.getKey(item).getNamespace().equals("minecraft"))
                        .map(ItemStack::new)
                        .filter(enchantment::canEnchant)
                        .forEach(items::add);
                for (ItemStack item : items) {
                    for (int rank = enchantment.getMinLevel(); rank <= enchantment.getMaxLevel(); rank++) {
                        var stack = item.copy();
                        EnchantmentHelper.setEnchantments(Map.of(enchantment, rank), stack);
                        sources.add(stack);
                    }
                }
            }

            // Preserve a focused enchanted item, including any additional enchantments.
            focuses.getItemStackFocuses(RecipeIngredientRole.INPUT)
                    .map(focus -> focus.getTypedValue().getIngredient())
                    .filter(stack -> !stack.is(amber.getItem()) && EnchantmentHelper.getEnchantments(stack)
                            .keySet().stream().anyMatch(enchantments::contains))
                    .map(stack -> stack.copyWithCount(1))
                    .forEach(sources::add);

            grid.createAndSetInputs(builder, List.of(List.of(amber), sources), 0, 0);
            grid.createAndSetOutputs(builder, List.of(recipe.getResultItem(level.registryAccess())));
        }
    }
}
