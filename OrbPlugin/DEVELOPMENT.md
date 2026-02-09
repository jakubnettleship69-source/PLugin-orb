# OrbPlugin Development Setup Guide

## Project Structure
```
OrbPlugin/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── orbplugin/
│   │   │           ├── OrbPlugin.java (Main plugin class)
│   │   │           ├── types/
│   │   │           │   └── OrbType.java
│   │   │           ├── managers/
│   │   │           │   ├── CruxManager.java
│   │   │           │   ├── OrbManager.java
│   │   │           │   ├── ShardManager.java
│   │   │           │   ├── EssenceManager.java
│   │   │           │   └── CooldownManager.java
│   │   │           ├── listeners/
│   │   │           │   ├── PlayerJoinListener.java
│   │   │           │   ├── PlayerDeathListener.java
│   │   │           │   ├── OrbGUIListener.java
│   │   │           │   ├── ShardPassiveListener.java
│   │   │           │   ├── EssenceAbilityListener.java
│   │   │           │   ├── PlayerInteractListener.java
│   │   │           │   └── EntityDamageListener.java
│   │   │           └── commands/
│   │   │               ├── OrbGUICommand.java
│   │   │               ├── EssenceCommand.java
│   │   │               └── CruxCommand.java
│   │   └── resources/
│   │       └── plugin.yml
├── pom.xml
└── README.md
```

## Building the Plugin

### Method 1: Using Maven (Recommended)
```bash
# Install Maven if you haven't already
# On Ubuntu/Debian:
sudo apt install maven

# Navigate to the plugin directory
cd OrbPlugin

# Build the plugin
mvn clean package

# The compiled JAR will be in target/OrbPlugin-1.0.jar
```

### Method 2: Manual Compilation
```bash
# Navigate to the plugin directory
cd OrbPlugin

# Create output directory
mkdir -p build

# Compile all Java files (replace with your Spigot JAR path)
javac -cp "/path/to/spigot-1.19.4.jar" -d build src/main/java/com/orbplugin/**/*.java

# Copy resources
cp -r src/main/resources/* build/

# Create JAR
cd build
jar cvf OrbPlugin.jar *
cd ..
mv build/OrbPlugin.jar .
```

## Installation

1. Copy `OrbPlugin.jar` to your server's `plugins` folder
2. Start or restart your Minecraft server
3. The plugin will create a `crux_data.yml` file automatically

## Testing Checklist

### Basic Functionality
- [ ] Players see Orb selection GUI on first join
- [ ] Selecting an orb gives the player the orb item
- [ ] Crux starts at 5 for new players
- [ ] `/essence` command shows player info
- [ ] `/crux` command shows current Crux

### Crux System
- [ ] Dying reduces Crux by 1
- [ ] Killing a player increases Crux by 1
- [ ] Crux caps at 10 and floors at 0
- [ ] At 0 Crux, essence breaks (message shown)

### Shard Passives (Test each orb type)
- [ ] Prosperity: Hero of Village effect, offhand smelting
- [ ] Bolt: Speed and Haste effects, Swift Sneak on leggings
- [ ] Hades: Fire Resistance, 25% ignite chance
- [ ] Brawn: Strength effect, Sharpness on sword
- [ ] Pelagic: Dolphin's Grace and Conduit Power, Depth Strider on boots
- [ ] Core: Health Boost, Protection on chestplate

### Essence Abilities (Test each orb type)
- [ ] Right-click abilities activate with proper cooldowns
- [ ] Left-click abilities activate on hit with proper cooldowns
- [ ] Abilities show cooldown messages when on cooldown
- [ ] Abilities check for sufficient Crux

### Admin Commands
- [ ] `/crux <player> set <amount>` works
- [ ] `/crux <player> add <amount>` works
- [ ] `/crux <player> remove <amount>` works
- [ ] `/essence reset` works (with admin permission)

## Known Limitations & Future Improvements

### Current Limitations
1. **Gist Dimension** - Not yet implemented (dimension creation requires additional work)
2. **Essence Trader** - Item not yet implemented
3. **Starvation Curse** - 30% failure rate needs additional tracking
4. **Price Reduction** - Requires NMS or ProtocolLib for villager trade modification
5. **Hot Rocks** - Fireball damage is default, custom damage not implemented

### Planned Features
- [ ] Gist Dimension with boss fight
- [ ] Essence Trader item for swapping essences
- [ ] Custom GUI textures and sounds
- [ ] Particle effects for all abilities
- [ ] Config file for customizable cooldowns and values
- [ ] Database support for larger servers
- [ ] PlaceholderAPI integration
- [ ] More orb types

## Troubleshooting

### Plugin won't load
- Check console for errors
- Verify Spigot/Paper version is 1.19+
- Ensure plugin.yml is properly formatted

### Abilities not working
- Check if player has sufficient Crux
- Verify cooldowns aren't active
- Check console for errors

### Passives not applying
- Ensure player has the shard in inventory
- Check if effects are being cleared by another plugin
- Try relogging to refresh effects

## API Version Compatibility

- **Minimum**: Spigot/Paper 1.19
- **Tested**: 1.19.4, 1.20.x
- **Recommended**: Paper 1.19+ for best performance

## Dependencies

None required. Plugin is standalone.

## Performance Considerations

- Crux data is saved to YAML file on changes
- Passive effects use permanent potion effects (no constant reapplication)
- Cooldowns are stored in memory (cleared on restart)
- Recommended for servers with < 100 players

## Contributing

When adding features:
1. Follow existing code structure
2. Add comments for complex logic
3. Test thoroughly before committing
4. Update README with new features

## License

Free to use and modify for your Minecraft server.
