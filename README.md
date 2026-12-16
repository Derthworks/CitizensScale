# CitizensScale

Resize [Citizens](https://citizensnpcs.co/) NPCs, from tiny to giant, with one command.

<p align="center"><img src="docs/images/banner.webp" width="720" alt="Derthworks, plugins that keep ticking" /></p>

<!-- Screenshots go in docs/images/. -->

<p align="center">
  <a href="https://modrinth.com/plugin/citizensscale"><img src="docs/images/badges/modrinth.png" height="56" alt="Download on Modrinth" /></a>
  <a href="https://discord.derthworks.com"><img src="docs/images/badges/discord-plural.png" height="56" alt="Discord" /></a>
  <a href="https://derthworks.com/plugins/citizensscale/"><img src="docs/images/badges/website.png" height="56" alt="Docs" /></a>
</p>

<p align="center">
  <img src="docs/images/badges/folia.png" height="56" alt="Folia" />
  <img src="docs/images/badges/paper.png" height="56" alt="Paper" />
  <img src="docs/images/badges/purpur.png" height="56" alt="Purpur" />
  <img src="docs/images/badges/spigot.png" height="56" alt="Spigot" />
</p>

## Features

- Any size from `0.0625` (1/16) to `16` times bigger, the full range Minecraft allows.
- **Folia support** in the same jar. Also Paper, Spigot and Purpur.
- **Minecraft 1.20.5 to 26.4.** The plugin checks what the server can do, not its version name, so new versions do not break it.
- Sizes are saved and come back after a restart.
- Works on the selected NPC or by id, also from the console and command blocks.
- Tells staff on join when a new version is out. It never downloads anything by itself.
- English and Turkish included, every message can be changed.

## Quick start

```
/npc select
/npcscale 2
```

| Command | What it does |
| --- | --- |
| `/npcscale <size> [id]` | Set the size |
| `/npcscale reset [id]` | Back to normal size |
| `/npcscale info [id]` | Show the saved size |
| `/npcscale reload` | Reload settings and messages |

| Permission | Default | Allows |
| --- | --- | --- |
| `citizensscale.use` | op | `/npcscale` |
| `citizensscale.reload` | op | `/npcscale reload` |
| `citizensscale.update` | op | Update message on join |

Settings, languages and troubleshooting: [derthworks.com/plugins/citizensscale](https://derthworks.com/plugins/citizensscale/)

## Requirements

- Minecraft 1.20.5 to 26.4, Java 21 or newer
- Paper, Spigot, Purpur or Folia
- Citizens, a build that supports your Minecraft version

## Data and privacy

- Update check: asks `api.modrinth.com` for new versions at start and every 6 hours. Turn off with `update-checker: false`.
- [bStats](https://bstats.org/): anonymous usage numbers. Turn off with `metrics: false`.

## Building

Java 21 and Maven:

```
mvn package
```

The jar is in `target/`. Releases are only published on [Modrinth](https://modrinth.com/plugin/citizensscale).

<p align="center">
  <a href="https://discord.derthworks.com"><img src="docs/images/discord.webp" width="560" alt="Join our Discord" /></a>
</p>

## License

[MIT](LICENSE). Made by [Derthworks](https://derthworks.com).
