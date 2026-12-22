package com.vomiter.soulfiredspells.common.item;

import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public final class EmptySoulFlameAmberItem extends Item {
    public EmptySoulFlameAmberItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(
                "tooltip.soulfiredspells.empty_soul_flame_amber.use",
                Component.translatable("enchantment.minecraft.soul_fire_aspect"),
                Component.translatable("enchantment.minecraft.soul_flame"),
                Component.translatable(SFSItems.SOUL_FLAME_AMBER.get().getDescriptionId())
        ).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.soulfiredspells.empty_soul_flame_amber.remainder").withStyle(ChatFormatting.GRAY));
    }
}
