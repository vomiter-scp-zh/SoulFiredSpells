This mod adds compatibility between [Iron's Spells 'n Spellbooks](https://www.curseforge.com/minecraft/mc-mods/irons-spells-n-spellbooks) and [Soul Fire'd](https://www.curseforge.com/minecraft/mc-mods/soul-fire-d).

## How To Start

- Get a Soul Flame Amber by either looting or crafting.
  - It can be found in burial chests at Ancient Battlegrounds, in a barrel in the Pyromancer Tower, or as a bonus reward from Citadel trial spawners.
  - You may also craft an Empty Soul Flame Amber by surrounding 1 Soul Sand with 8 Magma Cream. Empty Soul Flame Amber can be combined with an item or enchanted book that has **Soul Fire Aspect** or **Soul Flame** (Both are enchantments introduced by Soul Fire'd). 
  - You get the original item back with that enchantment removed. If it was the book's last enchantment, you get a regular book back.
- The Amber can then be crafted into either a Ring or a Necklace with 4 Gold Nuggets.
- Wear the accessory in corresponding curios slot, and see how your fire spells change.

## Spell Support

| Mod | Spells | Convertible |
| --- | --- | --- |
| Iron's Spells 'n Spellbooks | Blaze Storm, Burning Dash, Fire Arrow, Fireball, Firebolt, Fire Breath, Flaming Barrage, Flaming Strike, Heat Surge, Magma Bomb, Raise Hell, Scorch, Wall of Fire | Yes |
| GTBC's Spellbooks | Flames Reborn, Meteor Storm | Yes |
| Apprentice's Codex | Catch Flame, Combustion Jet, Thermal Process, Thermal Slice | Yes |
| Hazen ’N Stuff | Cinderous Step, Fiery Dagger (including Cinderous equipment variant), Scorching Slash | Yes |
| Hazen ’N Stuff | Soul Flame Bolt, Soul Flaming Strike | Already soul fire; not converted |
| Any mod | All other spells, including Artisan Smash and Magic Spear | Not convertible |

- Servers can exclude spells from the convertible list. 
- Converted spells are having configurable damage buff. The default is 1.15; set it to 1.0 for conversion without extra spell damage.
  - It affects converted fire spell damage and soul fire field damage, not ordinary or soul-fire burning damage.
- When converted, the fire spells that involves direct or indirect entity ignition changes the ignition type to Soul Fire.
- Some spells only change visually. Those spells receive no extra damage if they do not produce converted fire spell damage.
- Some spells are registered under the fire school type but has little usage of actual burning effect, fire block, and fire visual, so they're marked as inconvertible.
- Soul Fire conversion also works with the Spellbullet addon for Iron's Arms n' Artifices.

## Sorcery Soul Fire

- When a converted spell attempts to place a fire block (this usually needs `spellGriefing` being turned on), a **Sorcery Soul Fire** will be placed instead.
- It is a blue fire block that looks identical as Soul Fire. 
- It ignites entities with Soul Fire, which takes 2hp (1 heart) per second. (This behavior is governed by Soul Fire'd).
- Unlike Vanilla Soul Fire Block being restricted on Soul Sand and Soul Soil, it can exist on any block.
- Over time, Sorcery Soul Fire may change into vanilla Soul Fire or ordinary Fire depending on the block beneath.
- The optional `convert_soul_block` server config lets Sorcery Soul Fire turn sand beneath it into soul sand and dirt into soul soil. This is off by default.

## Client Rendering
- When wearing a converter, icons and scrolls of convertible spells are recolored programmatically.
- This feature can be turned off in client config.