package com.vomiter.soulfiredspells.common.item;

import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class EmptySoulFlameAmberItem extends Item {
    public EmptySoulFlameAmberItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack p_41421_, @Nullable Level p_41422_, List<Component> tooltip, TooltipFlag p_41424_) {
        tooltip.add(Component.translatable(
                "tooltip.soulfiredspells.empty_soul_flame_amber.use",
                Component.translatable("enchantment.minecraft.soul_fire_aspect"),
                Component.translatable("enchantment.minecraft.soul_flame"),
                Component.translatable(SFSItems.SOUL_FLAME_AMBER.get().getDescriptionId())
        ).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.soulfiredspells.empty_soul_flame_amber.remainder").withStyle(ChatFormatting.GRAY));
    }
}
