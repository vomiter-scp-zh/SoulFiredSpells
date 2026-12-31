package com.vomiter.soulfiredspells.command;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.vomiter.soulfiredspells.common.conversion.SoulConversionHelpers;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.event.RegisterCommandsEvent;

import java.util.Comparator;

public final class SFSDevCommands {
    private static final int CHEST_SIZE = 27;

    private SFSDevCommands() {}

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("sfs")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("give_fire_scrolls")
                        .executes(context -> giveFireScrolls(context.getSource()))));
    }

    private static int giveFireScrolls(CommandSourceStack source) throws CommandSyntaxException {
        var player = source.getPlayerOrException();
        var scrolls = SpellRegistry.getEnabledSpells().stream()
                .filter(SoulConversionHelpers::canConvertFireMagic)
                .sorted(Comparator.comparing(spell -> spell.getSpellResource().toString()))
                .map(spell -> {
                    var scroll = new ItemStack(ItemRegistry.SCROLL.get());
                    ISpellContainer.createScrollContainer(spell, spell.getMaxLevel(), scroll);
                    return scroll;
                })
                .toList();

        int chestCount = 0;
        for (int start = 0; start < scrolls.size(); start += CHEST_SIZE) {
            var chest = new ItemStack(Items.CHEST);
            var contents = NonNullList.withSize(CHEST_SIZE, ItemStack.EMPTY);
            int end = Math.min(start + CHEST_SIZE, scrolls.size());
            for (int index = start; index < end; index++) {
                contents.set(index - start, scrolls.get(index));
            }
            BlockItem.setBlockEntityData(chest, BlockEntityType.CHEST,
                    ContainerHelper.saveAllItems(new CompoundTag(), contents));
            player.getInventory().placeItemBackInInventory(chest);
            chestCount++;
        }

        int totalChests = chestCount;
        source.sendSuccess(() -> Component.literal("Gave " + scrolls.size()
                + " supported fire spell scrolls in " + totalChests + " chest(s)."), false);
        return scrolls.size();
    }
}
