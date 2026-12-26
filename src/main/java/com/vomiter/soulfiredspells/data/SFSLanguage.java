package com.vomiter.soulfiredspells.data;

import com.vomiter.soulfiredspells.SoulFiredSpells;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

final class SFSLanguage extends LanguageProvider {
    private final boolean traditionalChinese;

    SFSLanguage(PackOutput output, String locale) {
        super(output, SoulFiredSpells.MODID, locale);
        traditionalChinese = locale.equals("zh_tw");
    }

    @Override
    protected void addTranslations() {
        addLang("itemGroup." + SoulFiredSpells.MODID, "靈火咒術", "Soul Fire'd Spells");
        addLang("item", "empty_soul_flame_amber", "空殼靈火珀", "Empty Soul Flame Amber");
        addLang("item", "soul_flame_amber", "靈火珀", "Soul Flame Amber");
        addLang("item", "soul_flame_necklace", "靈火項鍊", "Soul Flame Necklace");
        addLang("item", "soul_flame_ring", "靈火戒指", "Soul Flame Ring");
        addLang("block", "sorcery_soul_fire", "術法靈魂火", "Sorcery Soul Fire");
        addLang("tooltip", "empty_soul_flame_amber.use", "與帶有「%1$s」或「%2$s」附魔的書或工具合成可以製作%3$s。", "Craft with an item enchanted with %1$s or %2$s to make %3$s.");
        addLang("tooltip", "empty_soul_flame_amber.remainder", "附魔物品不會消耗，只有靈火附魔被移除，", "The enchantment provider is not consumed. Only soul-fire-related enchantment is removed.");
    }

    private void addLang(String category, String entry, String zh, String en) {
        addLang(category + "." + SoulFiredSpells.MODID + "." + entry, zh, en);
    }

    private void addLang(String key, String zh, String en) {
        add(key, traditionalChinese ? zh : en);
    }
}
