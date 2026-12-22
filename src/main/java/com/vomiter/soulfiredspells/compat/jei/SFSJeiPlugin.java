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
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public final class SFSJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(SoulFiredSpells.MODID, "jei");
    }

    @Override
    public void registerVanillaCategoryExtensions(IVanillaCategoryExtensionRegistration registration) {
        registration.getCraftingCategory().addExtension(SoulFlameExtractionRecipe.class, new ExtractionExtension());
    }

    private static final class ExtractionExtension implements ICraftingCategoryExtension<SoulFlameExtractionRecipe> {
        @Override
        public void setRecipe(RecipeHolder<SoulFlameExtractionRecipe> holder, IRecipeLayoutBuilder builder,
                              ICraftingGridHelper grid, IFocusGroup focuses) {
            var level = Minecraft.getInstance().level;
            var registries = level.registryAccess();
            var enchantments = registries.registryOrThrow(Registries.ENCHANTMENT);
            var recipe = holder.value();
            var amber = new ItemStack(SFSItems.EMPTY_SOUL_FLAME_AMBER.get());
            List<ItemStack> sources = new ArrayList<>();

            for (var key : List.of(SoulFlameExtractionRecipe.SOUL_FIRE_ASPECT, SoulFlameExtractionRecipe.SOUL_FLAME)) {
                enchantments.getHolder(key).ifPresent(enchantment -> {
                    List<ItemStack> items = new ArrayList<>();
                    items.add(new ItemStack(Items.ENCHANTED_BOOK));
                    enchantment.value().definition().supportedItems().forEach(item -> items.add(new ItemStack(item)));
                    for (var item : items) {
                        for (int rank = enchantment.value().getMinLevel(); rank <= enchantment.value().getMaxLevel(); rank++) {
                            var stack = item.copy();
                            int enchantmentLevel = rank;
                            EnchantmentHelper.updateEnchantments(stack, mutable -> mutable.set(enchantment, enchantmentLevel));
                            sources.add(stack);
                        }
                    }
                });
            }

            // Preserve a focused enchanted item, including any additional enchantments.
            focuses.getItemStackFocuses(RecipeIngredientRole.INPUT)
                    .map(focus -> focus.getTypedValue().getIngredient())
                    .filter(stack -> recipe.matches(CraftingInput.of(2, 1, List.of(amber, stack)), level))
                    .map(stack -> stack.copyWithCount(1))
                    .forEach(sources::add);

            grid.createAndSetInputs(builder, List.of(List.of(amber), sources), 0, 0);
            grid.createAndSetOutputs(builder, List.of(recipe.getResultItem(registries)))
                    .addRichTooltipCallback((slot, tooltip) -> {
                        tooltip.add(Component.translatable("jei.soulfiredspells.soul_flame_extraction.remainder"));
                        tooltip.add(Component.translatable("jei.soulfiredspells.soul_flame_extraction.book"));
                    });
        }
    }
}
