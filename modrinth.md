<!-- Modrinth project description. Paste into Modrinth > Settings > Description. Images load from the GitHub repo. -->

**Resize any Citizens NPC, from tiny to giant, with one command.**

![Folia](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/folia.png) ![Paper](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/paper.png) ![Purpur](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/purpur.png) ![Spigot](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/spigot.png)

```
/npc select
/npcscale 2
```

## Why CitizensScale

![Folia ready](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/folia.webp)

- **Folia ready.** One jar for Folia, Paper, Spigot and Purpur.
- **Minecraft 1.20.5 to 26.4.** It checks what your server can do instead of reading the version name, so new Minecraft versions do not turn it off.
- **The full size range:** from 0.0625 (1/16) to 16 times bigger.
- **Saved:** sizes come back after a restart and are cleaned up when you remove an NPC.
- **Console friendly:** use an NPC id from the console or a command block.
- **Update notices:** staff see the new version and a link when they join. Nothing is downloaded for you.
- **Your language:** English and Turkish included, every message can be edited.

## Ideas

- A giant boss or statue at spawn
- Tiny pets, fairies and children
- Shopkeepers that stand out in a crowded market

## Commands

| Command | What it does |
| --- | --- |
| `/npcscale <size> [id]` | Set the size |
| `/npcscale reset [id]` | Back to normal size |
| `/npcscale info [id]` | Show the saved size |
| `/npcscale reload` | Reload settings and messages |

Permissions: `citizensscale.use`, `citizensscale.reload`, `citizensscale.update` (all op by default).

## Requirements

- [Citizens](https://citizensnpcs.co/), a build that supports your Minecraft version
- Java 21 or newer

## Data

- Checks `api.modrinth.com` for updates at start and every 6 hours (`update-checker: false` turns it off).
- Sends anonymous usage numbers to [bStats](https://bstats.org/) (`metrics: false` turns it off).

## Links

[![Join our Discord](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/discord.webp)](https://discord.derthworks.com)

[![Discord](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/discord-plural.png)](https://discord.derthworks.com) [![Docs](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/website.png)](https://derthworks.com/plugins/citizensscale/) [![Source on GitHub](https://raw.githubusercontent.com/Derthworks/CitizensScale/main/docs/images/badges/github.png)](https://github.com/Derthworks/CitizensScale)

Made by [Derthworks](https://derthworks.com). Free and open source under MIT.
