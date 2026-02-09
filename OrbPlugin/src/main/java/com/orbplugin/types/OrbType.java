package com.orbplugin.types;

import org.bukkit.Material;
import org.bukkit.ChatColor;

public enum OrbType {
    PROSPERITY(
        "Prosperity Orb",
        ChatColor.GREEN,
        Material.LIME_DYE,
        "🌱 The orb of prosperity and trade"
    ),
    BOLT(
        "Bolt Orb",
        ChatColor.YELLOW,
        Material.YELLOW_DYE,
        "⚡ The orb of speed and lightning"
    ),
    HADES(
        "Hades Orb",
        ChatColor.RED,
        Material.RED_DYE,
        "🔥 The orb of fire and destruction"
    ),
    BRAWN(
        "Brawn Orb",
        ChatColor.DARK_RED,
        Material.ORANGE_DYE,
        "💪 The orb of strength and power"
    ),
    PELAGIC(
        "Pelagic Orb",
        ChatColor.AQUA,
        Material.CYAN_DYE,
        "🌊 The orb of the ocean depths"
    ),
    CORE(
        "Core Orb",
        ChatColor.LIGHT_PURPLE,
        Material.PINK_DYE,
        "❤️ The orb of vitality and endurance"
    );
    
    private final String displayName;
    private final ChatColor color;
    private final Material material;
    private final String description;
    
    OrbType(String displayName, ChatColor color, Material material, String description) {
        this.displayName = displayName;
        this.color = color;
        this.material = material;
        this.description = description;
    }
    
    public String getDisplayName() {
        return color + displayName;
    }
    
    public ChatColor getColor() {
        return color;
    }
    
    public Material getMaterial() {
        return material;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getShardName() {
        return displayName.replace("Orb", "Shard");
    }
    
    public String getEssenceName() {
        return displayName.replace("Orb", "Essence");
    }
}
