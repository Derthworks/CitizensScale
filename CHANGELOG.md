# Changelog

## 1.1.0

- Works on Minecraft 1.20.5 to 26.4. Version 1.0.0 turned itself off on 26.1 and newer.
- Folia support, same jar.
- New: `/npcscale <size> <id>`, `/npcscale info`, `/npcscale reload`. The command now works from the console with an id.
- New: update notice on join for staff with `citizensscale.update`. Nothing is downloaded.
- New: language files `lang/en.yml` and `lang/tr.yml`.
- Sizes moved from `config.yml` to `scales.yml`. The move happens by itself on first start.
- Sizes below 0.0625 are refused, Minecraft could not show them anyway.
- Removing an NPC with `/npc remove` also removes its saved size.
- If Citizens is not running, CitizensScale says so and turns itself off instead of throwing errors.
