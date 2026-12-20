package com.vomiter.soulfiredspells.common.recipe;

import com.vomiter.soulfiredspells.registry.SFSItems;
import com.vomiter.soulfiredspells.registry.SFSRecipeSerializers;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;

public final class SoulFlameExtractionRecipe extends CustomRecipe {
    private static final ResourceKey<Enchantment> SOUL_FIRE_ASPECT = ResourceKey.create(
            Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("soul_fire_aspect"));
    private static final ResourceKey<Enchantment> SOUL_FLAME = ResourceKey.create(
            Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("soul_flame"));

    public SoulFlameExtractionRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return findSource(input) != null;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return findSource(input) != null ? getResultItem(registries) : ItemStack.EMPTY;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(SFSItems.SOUL_FLAME_AMBER.get());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        var result = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        Source source = findSource(input);
        if (source == null) {
            return result;
        }

        ItemStack remainder = input.getItem(source.slot()).copyWithCount(1);
        var enchantments = EnchantmentHelper.updateEnchantments(remainder,
                mutable -> mutable.removeIf(holder -> holder.is(source.enchantment())));
        if (remainder.is(Items.ENCHANTED_BOOK) && enchantments.isEmpty()) {
            remainder = remainder.transmuteCopy(Items.BOOK);
            remainder.remove(DataComponents.STORED_ENCHANTMENTS);
        }
        result.set(source.slot(), remainder);
        return result;
    }

    private static Source findSource(CraftingInput input) {
        if (input.ingredientCount() != 2) {
            return null;
        }

        boolean hasEmptyAmber = false;
        Source source = null;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.is(SFSItems.EMPTY_SOUL_FLAME_AMBER.get())) {
                hasEmptyAmber = true;
                continue;
            }

            var enchantments = EnchantmentHelper.getEnchantmentsForCrafting(stack).keySet();
            if (enchantments.stream().anyMatch(holder -> holder.is(SOUL_FIRE_ASPECT))) {
                source = new Source(slot, SOUL_FIRE_ASPECT);
            } else if (enchantments.stream().anyMatch(holder -> holder.is(SOUL_FLAME))) {
                source = new Source(slot, SOUL_FLAME);
            }
        }
        return hasEmptyAmber ? source : null;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SFSRecipeSerializers.SOUL_FLAME_EXTRACTION.get();
    }

    private record Source(int slot, ResourceKey<Enchantment> enchantment) {}
}
