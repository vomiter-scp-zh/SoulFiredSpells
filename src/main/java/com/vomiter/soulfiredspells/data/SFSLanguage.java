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
            add("itemGroup.soulfiredspells", "靈火咒術");
            addItem(SFSItems.EMPTY_SOUL_FLAME_AMBER, "空殼靈火珀");
            addItem(SFSItems.SOUL_FLAME_AMBER, "靈火珀");
            addItem(SFSItems.SOUL_FLAME_NECKLACE, "靈火項鍊");
            addItem(SFSItems.SOUL_FLAME_RING, "靈火戒指");
            addBlock(SFSBlocks.SORCERY_SOUL_FIRE, "術法靈魂火");
            add("tooltip.soulfiredspells.empty_soul_flame_amber.use", "與帶有「%1$s」或「%2$s」附魔的書或工具合成可以製作%3$s。");
            add("tooltip.soulfiredspells.empty_soul_flame_amber.remainder", "附魔物品不會消耗，只有靈火附魔被移除，");
        } else {
            add("itemGroup.soulfiredspells", "Soul Fire'd Spells");
            addItem(SFSItems.EMPTY_SOUL_FLAME_AMBER, "Empty Soul Flame Amber");
            addItem(SFSItems.SOUL_FLAME_AMBER, "Soul Flame Amber");
            addItem(SFSItems.SOUL_FLAME_NECKLACE, "Soul Flame Necklace");
            addItem(SFSItems.SOUL_FLAME_RING, "Soul Flame Ring");
            addBlock(SFSBlocks.SORCERY_SOUL_FIRE, "Sorcery Soul Fire");
            add("tooltip.soulfiredspells.empty_soul_flame_amber.use", "Craft with an item enchanted with %1$s or %2$s to make %3$s.");
            add("tooltip.soulfiredspells.empty_soul_flame_amber.remainder", "The enchantment provider is not consumed. Only soul-fire-related enchantment is removed.");
        }
    }
}
