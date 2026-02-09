# OrbPlugin - Quick Start Guide

## What is OrbPlugin?

OrbPlugin is a comprehensive Minecraft server plugin that adds an RPG-style progression system with Orbs, Shards, and Essences. Players choose their initial Orb on first join, which determines their unique abilities throughout the game.

## Quick Installation

### 1. Build the Plugin

**Option A: Using Maven (Recommended)**
```bash
cd OrbPlugin
chmod +x build.sh
./build.sh
```

**Option B: Manual with Maven**
```bash
cd OrbPlugin
mvn clean package
```

The compiled JAR will be at: `target/OrbPlugin-1.0.jar`

### 2. Install on Your Server

1. Copy `OrbPlugin-1.0.jar` to your server's `plugins` folder
2. Start or restart your Minecraft server
3. Done! The plugin is now active

## First Time Player Experience

1. **Player joins server** → Automatic Orb selection GUI appears
2. **Choose an Orb** → 6 unique options (Prosperity, Bolt, Hades, Brawn, Pelagic, Core)
3. **Receive Orb item** → Starting point of your journey
4. **Upgrade to Shard** → Use an upgrade item (custom implementation)
5. **Upgrade to Essence** → Use an essence upgrade (custom implementation)

## Core Game Mechanics

### Crux Multipliers (The Heart of the System)
- **Starting Amount**: 5
- **Max**: 10 | **Min**: 0
- **Death**: -1 Crux
- **Kill**: +1 Crux (if above 0)
- **At 0 Crux**: Essence breaks → Must defeat Gist Sovereign to restore

### Progression Path
```
Orb → Shard → Essence
 ↓      ↓       ↓
Base   Passive  Active
Item   Buffs    Abilities
```

## The 6 Orb Types

### 🌱 Prosperity (Trade & Fortune)
- **Shard**: Hero of Village I, instant offhand smelting
- **Essence**: Reduce villager prices, scramble enemy hotbar

### ⚡ Bolt (Speed & Lightning)
- **Shard**: Speed I & Haste I, Swift Sneak III on leggings
- **Essence**: Dash ability, summon lightning strikes

### 🔥 Hades (Fire & Destruction)
- **Shard**: Fire Resistance, 25% ignite on hit
- **Essence**: Volcanic eruption, shoot fireballs

### 💪 Brawn (Strength & Power)
- **Shard**: Strength I, Sharpness IV on sword
- **Essence**: Dizzying hex, energy surge damage

### 🌊 Pelagic (Ocean Mastery)
- **Shard**: Dolphin's Grace & Conduit Power, Depth Strider II on boots
- **Essence**: Air riptide launches, damaging rain

### ❤️ Core (Vitality & Defense)
- **Shard**: Health Boost, Protection III on chestplate
- **Essence**: Temporary immortality, starvation curse

## Basic Commands

### For Players
- `/essence` - View your current orb/shard/essence and Crux count
- `/crux` - Quick check of your Crux Multipliers

### For Admins
- `/crux <player> set <amount>` - Set a player's Crux
- `/crux <player> add <amount>` - Add Crux to a player
- `/crux <player> remove <amount>` - Remove Crux from a player
- `/essence reset` - Reset a player's progression

Admin commands require permission: `orbplugin.admin`

## Configuration

The plugin automatically creates:
- `crux_data.yml` - Stores player Crux values

No additional configuration needed! The plugin works out of the box.

## Server Requirements

- **Minecraft Version**: 1.19+ (Spigot or Paper)
- **Java Version**: 17+
- **Recommended**: Paper 1.19+ for best performance

## Testing Your Installation

1. Join your server as a new player
2. You should see the Orb selection GUI
3. Choose an orb
4. Run `/essence` to verify you received it
5. Run `/crux` to verify you have 5 Crux Multipliers

If all these work, your installation is successful! ✓

## Common Issues & Solutions

**Q: GUI doesn't appear on join**
- Check console for errors
- Verify the plugin loaded (type `/plugins` in console)
- Try `/orbgui` command manually

**Q: Abilities aren't working**
- Check Crux count with `/crux`
- Abilities require Crux > 0
- Ensure you're using the correct item (shard vs essence)

**Q: Passive effects not applying**
- Must have shard item in inventory
- Try relogging to refresh effects
- Check for conflicting plugins

## Next Steps

1. Read `README.md` for complete feature list
2. Read `DEVELOPMENT.md` for customization options
3. Configure upgrade items (custom implementation)
4. Implement Gist Dimension (future feature)

## Getting Help

- Check `README.md` for detailed documentation
- Check `DEVELOPMENT.md` for technical details
- Review console logs for error messages

## File Structure Overview

```
OrbPlugin/
├── build.sh              ← Build script
├── pom.xml               ← Maven configuration
├── README.md             ← Full documentation
├── DEVELOPMENT.md        ← Developer guide
├── QUICKSTART.md         ← This file
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/orbplugin/
    │   │       ├── OrbPlugin.java
    │   │       ├── types/
    │   │       ├── managers/
    │   │       ├── listeners/
    │   │       └── commands/
    │   └── resources/
    │       └── plugin.yml
```

## Credits

Created for Minecraft server owners who want a unique RPG progression system.

Happy gaming! 🎮
