# WahsarXP

A small Spigot 1.16.5 plugin that replaces Minecraft's XP with our own level system, made for the WahsarCraft server. Every level takes 1000 XP, however high you are.

## Commands

| Command | What it does |
|---|---|
| `/WahsarXP` | Show your level and progress |
| `/WahsarXP view <player>` | Show someone else's |
| `/WahsarXP Admin Add xp <player> <amount>` | Give XP |
| `/WahsarXP Admin Add levels <player> <amount>` | Give levels |
| `/WahsarXP Admin Remove xp <player> <amount>` | Take XP away |
| `/WahsarXP Admin Remove levels <player> <amount>` | Take levels away |
| `/WahsarXP Admin clear <player>` | Reset a player |

Levels are saved as one JSON file per player in `wahsarcraft/xp/`, in the server folder.

## Build

You need a JDK 16 or later and Maven.

```bash
mvn clean package
```

Then copy the jar from `target/` to the server's `plugins` folder.

## Before using it

The admin commands don't check any permission yet, so any player can run them. Adding more than 1000 XP at once also only gives one level.
