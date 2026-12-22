This mod adds compatibility between [Iron's Spells 'n Spellbooks](https://www.curseforge.com/minecraft/mc-mods/irons-spells-n-spellbooks) and [Soul Fire'd](https://www.curseforge.com/minecraft/mc-mods/soul-fire-d).

## How To Start

- Get a Soul Flame Amber by either looting or crafting.
  - It can be found in burial chests at Ancient Battlegrounds, in a barrel in the Pyromancer Tower, or as a bonus reward from Citadel trial spawners.
  - You may also craft an Empty Soul Flame Amber by surrounding 1 Soul Sand with 8 Magma Cream. Empty Soul Flame Amber can be combined with an item or enchanted book that has **Soul Fire Aspect** or **Soul Flame** (Both are enchantments introduced by Soul Fire'd). 
  - You get the original item back with that enchantment removed. If it was the book's last enchantment, you get a regular book back.
- The Amber can then be crafted into either a Ring or a Necklace with 4 Gold Nugget.
- Wear the accessory in corresponding curios slot, and see how your fire spells change. Be careful that the jewelry is not unbreakable.

## Spell Support

| Mod | Spells | Convertible |
| --- | --- | --- |
| Iron's Spells 'n Spellbooks | Blaze Storm, Burning Dash, Firebolt, Fire Breath, Flaming Barrage, Flaming Strike, Heat Surge, Magma Bomb, Raise Hell, Scorch, Wall of Fire | Yes; consumes durability |
| Iron's Spells 'n Spellbooks | Fire Arrow, Fireball | Yes; consumes durability only if `spellGriefing` is enabled |
| GTBC's Spellbooks | Flames Reborn | Yes; no durability cost |
| GTBC's Spellbooks | Meteor Storm | Yes; consumes durability only if `spellGriefing` is enabled |
| Apprentice's Codex | Catch Flame, Combustion Jet, Thermal Process | Yes; consumes durability |
| Apprentice's Codex | Thermal Slice | Yes; no durability cost |
| Any mod | All other spells, including Artisan Smash and Magic Spear | Not convertible |

- These are the default rules. Servers can also disable durability costs or exclude spells from convertible list.
- When converted, the fire spells that involves direct or indirect entity ignition changes the ignition type to Soul Fire.
- Despite the visual conversion, some spells only impact the world differently when `spellGriefing` config of ISS is turned on. Therefore, whether they consume durability of a converter depends on the config setting.
- Some spells had nothing to do with placing fire block or setting entity on fire, while they do use fire elements in their visual, so they're convertible without cost inherently.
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