package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import com.vomiter.soulfiredspells.registry.SFSBlocks;
import com.vomiter.soulfiredspells.registry.SFSItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

final class SFSLanguage extends LanguageProvider {
    private final String locale;

    SFSLanguage(PackOutput output, String locale) {
        super(output, SoulFiredSpells.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        if (locale.equals("zh_tw")) {
            add("itemGroup.soulfiredspells", "靈魂烈焰法術");
            addItem(SFSItems.EMPTY_SOUL_FLAME_AMBER, "空靈魂烈焰琥珀");
            addItem(SFSItems.SOUL_FLAME_AMBER, "靈魂烈焰琥珀");
            addItem(SFSItems.SOUL_FLAME_NECKLACE, "靈魂烈焰項鍊");
            addItem(SFSItems.SOUL_FLAME_RING, "靈魂烈焰戒指");
            addBlock(SFSBlocks.SORCERY_SOUL_FIRE, "術法靈魂火");
            add("jei.soulfiredspells.soul_flame_extraction.remainder", "返還原物品，只移除靈魂火附魔。");
            add("jei.soulfiredspells.soul_flame_extraction.book", "若附魔書不再有附魔，則返還普通書。");
        } else {
            add("itemGroup.soulfiredspells", "Soul Fire'd Spells");
            addItem(SFSItems.EMPTY_SOUL_FLAME_AMBER, "Empty Soul Flame Amber");
            addItem(SFSItems.SOUL_FLAME_AMBER, "Soul Flame Amber");
            addItem(SFSItems.SOUL_FLAME_NECKLACE, "Soul Flame Necklace");
            addItem(SFSItems.SOUL_FLAME_RING, "Soul Flame Ring");
            addBlock(SFSBlocks.SORCERY_SOUL_FIRE, "Sorcery Soul Fire");
            add("jei.soulfiredspells.soul_flame_extraction.remainder", "Returns the original item with only soul fire enchantment removed.");
            add("jei.soulfiredspells.soul_flame_extraction.book", "An enchanted book with no enchantments remaining becomes a regular book.");
        }
    }
}
