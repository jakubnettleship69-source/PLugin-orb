# Orb Plugin - Minecraft Server Plugin

A comprehensive Minecraft plugin featuring an Orb/Shard/Essence system with Crux Multipliers.

## Features

### 🌟 Orb System
When players join the server for the first time, they choose from 6 unique orbs:
- 🌱 **Prosperity Orb** - Trade and fortune
- ⚡ **Bolt Orb** - Speed and lightning
- 🔥 **Hades Orb** - Fire and destruction
- 💪 **Brawn Orb** - Strength and power
- 🌊 **Pelagic Orb** - Ocean mastery
- ❤️ **Core Orb** - Vitality and endurance

### 🪙 Crux Multiplier System
- Start with **5 Crux Multipliers**
- Maximum: **10**, Minimum: **0**
- **Lose 1** on death
- **Gain 1** on player kill (if above 0)
- At **0 Crux**: Your essence breaks and you're sent to the Gist Dimension
- Restore by defeating **The Gist Sovereign** (sets Crux to 3)

### 🧱 Shard Abilities (Passive)
Upgrade your Orb to a Shard for always-active passive abilities:

**Prosperity Shard:**
- Permanent Hero of the Village I
- Instant smelting for items in offhand

**Bolt Shard:**
- Permanent Speed I & Haste I
- Auto Swift Sneak III on leggings

**Hades Shard:**
- Permanent Fire Resistance
- 25% chance to ignite enemies on hit

**Brawn Shard:**
- Permanent Strength I
- Auto Sharpness IV on sword

**Pelagic Shard:**
- Permanent Dolphin's Grace & Conduit Power
- Auto Depth Strider II on boots

**Core Shard:**
- Permanent Health Boost
- Auto Protection III on chestplate

### 🔥 Essence Abilities (Active)
Upgrade your Shard to an Essence for powerful abilities. All abilities consume Crux Multipliers.

**Prosperity Essence:**
- **Right Click** - Price Reduction (1min CD): All villager trades cost 1 emerald for 30s
- **Left Click** - Scramble (1:30min CD): Disorganize enemy's hotbar on hit

**Bolt Essence:**
- **Right Click** - Bolt Dash (15s CD): Dash forward up to 2 times
- **Left Click** - Lightning Strikes (1min CD): Summon lightning + super speed for 25s

**Hades Essence:**
- **Right Click** - Volcanic Eruption (1min CD): Ring of fire with Wither & Blindness
- **Left Click** - Hot Rocks (1min CD): Shoot fireball dealing 5 hearts

**Brawn Essence:**
- **Right Click** - Dizzying Hex (1min CD): Nausea II, Slowness II, Mining Fatigue II for 15s
- **Left Click** - Energy Surge (1:30min CD): 1 heart/second ticking damage

**Pelagic Essence:**
- **Right Click** - Poseidon's Soar (30s CD): 3 Riptide launches in air
- **Left Click** - Poseidon's Rain (1:30min CD): Particle rain damages nearby players

**Core Essence:**
- **Right Click** - Immortality (1min CD): Take no damage temporarily
- **Left Click** - Starvation Curse (1:30min CD): Enemy actions have 30% success rate

## Commands

### Player Commands
- `/orbgui` - Open the orb selection GUI (only if you haven't rolled yet)
- `/essence` or `/essence info` - View your current essence and Crux status
- `/crux` - Check your Crux Multipliers

### Admin Commands
- `/essence reset` - Reset a player's essence (requires permission: `orbplugin.admin`)
- `/crux <player> set <amount>` - Set a player's Crux (requires permission: `orbplugin.admin`)
- `/crux <player> add <amount>` - Add Crux to a player (requires permission: `orbplugin.admin`)
- `/crux <player> remove <amount>` - Remove Crux from a player (requires permission: `orbplugin.admin`)

## Installation

1. Download the plugin JAR file
2. Place it in your server's `plugins` folder
3. Restart your server
4. Configure as needed

## Building from Source

### Requirements
- Java 17 or higher
- Maven (optional, if using build script)

### Build Steps
1. Clone or download the source code
2. Navigate to the plugin directory
3. Compile the Java files
4. Package into a JAR file

## Permissions

- `orbplugin.admin` - Access to admin commands (reset, crux management)

## Configuration

The plugin automatically creates a `crux_data.yml` file to store player Crux Multiplier values.

## Notes

- Players automatically see the Orb selection GUI on first join
- Shard passive abilities are always active when the item is in inventory
- Essence abilities require Crux Multipliers > 0 to function
- Cooldowns persist between server restarts
- All data is automatically saved

## Future Features

- Gist Dimension implementation
- Essence Trader item
- Additional orb types
- Customizable cooldowns
- More visual effects

## Support

For issues or questions, please contact the plugin developer.

## Version

Current Version: 1.0
Minecraft Version: 1.19+
API Version: 1.19

## License

This plugin is provided as-is for Minecraft server use.
