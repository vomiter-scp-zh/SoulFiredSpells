package com.vomiter.soulfiredspells.common.recipe;

import com.vomiter.soulfiredspells.registry.SFSItems;
import com.vomiter.soulfiredspells.registry.SFSRecipeSerializers;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

public final class SoulFlameExtractionRecipe extends CustomRecipe {
    public static final ResourceKey<Enchantment> SOUL_FIRE_ASPECT = ResourceKey.create(
            Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("soul_fire_aspect"));
    public static final ResourceKey<Enchantment> SOUL_FLAME = ResourceKey.create(
            Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace("soul_flame"));

    public SoulFlameExtractionRecipe(ResourceLocation p_252125_, CraftingBookCategory p_249010_) {
        super(p_252125_, p_249010_);
    }


    @Override
    public boolean matches(CraftingContainer input, Level p_44003_) {
        return findSource(input) != null;
    }

    @Override
    public ItemStack assemble(CraftingContainer input, RegistryAccess registries) {
        return findSource(input) != null ? getResultItem(registries) : ItemStack.EMPTY;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess p_267025_) {
        return new ItemStack(SFSItems.SOUL_FLAME_AMBER.get());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer input) {
        var result = NonNullList.withSize(input.getContainerSize(), ItemStack.EMPTY);
        Source source = findSource(input);
        if (source == null) {
            return result;
        }

        ItemStack remainder = input.getItem(source.slot()).copyWithCount(1);
        var enchantments = EnchantmentHelper.getEnchantments(remainder);
        enchantments.remove(ForgeRegistries.ENCHANTMENTS.getValue(source.enchantment().location()));
        if (remainder.getItem() instanceof EnchantedBookItem) {
            remainder.removeTagKey(EnchantedBookItem.TAG_STORED_ENCHANTMENTS);
            remainder.removeTagKey(ItemStack.TAG_ENCH);
            if (enchantments.isEmpty()) {
                ItemStack book = new ItemStack(Items.BOOK);
                book.setTag(remainder.getTag());
                remainder = book;
            }
        }
        EnchantmentHelper.setEnchantments(enchantments, remainder);
        result.set(source.slot(), remainder);
        return result;
    }

    private static Source findSource(CraftingContainer input) {
        if (input.getItems().stream().filter(stack -> !stack.isEmpty()).count() != 2) {
            return null;
        }

        boolean hasEmptyAmber = false;
        Source source = null;
        for (int slot = 0; slot < input.getContainerSize(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.is(SFSItems.EMPTY_SOUL_FLAME_AMBER.get())) {
                hasEmptyAmber = true;
                continue;
            }

            var enchantments = EnchantmentHelper.getEnchantments(stack).keySet();
            if (enchantments.stream().anyMatch(holder -> Objects.equals(ForgeRegistries.ENCHANTMENTS.getKey(holder), SOUL_FIRE_ASPECT.location()))) {
                source = new Source(slot, SOUL_FIRE_ASPECT);
            } else if (enchantments.stream().anyMatch(holder -> Objects.equals(ForgeRegistries.ENCHANTMENTS.getKey(holder), SOUL_FLAME.location()))) {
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
