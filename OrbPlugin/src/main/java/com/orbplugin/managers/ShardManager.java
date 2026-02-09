package com.orbplugin.managers;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class ShardManager {
    private final OrbPlugin plugin;
    private final Map<UUID, OrbType> playerShards;
    
    public ShardManager(OrbPlugin plugin) {
        this.plugin = plugin;
        this.playerShards = new HashMap<>();
    }
    
    public void giveShard(Player player, OrbType type) {
        playerShards.put(player.getUniqueId(), type);
        
        ItemStack shard = new ItemStack(Material.PRISMARINE_SHARD);
        ItemMeta meta = shard.getItemMeta();
        
        meta.setDisplayName(type.getColor() + type.getShardName());
        
        List<String> lore = new ArrayList<>();
        lore.add("§7" + getShardDescription(type));
        lore.add("");
        lore.add("§6Side Ability 1: §e" + getShardAbility1(type));
        lore.add("§6Side Ability 2: §e" + getShardAbility2(type));
        lore.add("");
        lore.add("§aPassive abilities are always active");
        lore.add("§7when held or in inventory.");
        
        meta.setLore(lore);
        shard.setItemMeta(meta);
        // mark shard as soulbound
        com.orbplugin.utils.ItemUtils.setSoulbound(shard, plugin);
        
        player.getInventory().addItem(shard);
        player.sendMessage("§aYour orb has been upgraded to a " + type.getColor() + type.getShardName() + "§a!");
    }
    
    private String getShardDescription(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Trade and fortune follow you";
            case BOLT: return "Speed and haste are yours";
            case HADES: return "Fire cannot harm you";
            case BRAWN: return "Strength flows through you";
            case PELAGIC: return "The ocean welcomes you";
            case CORE: return "Vitality sustains you";
            default: return "";
        }
    }
    
    private String getShardAbility1(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Hero of the Village I";
            case BOLT: return "Speed I & Haste I";
            case HADES: return "Fire Resistance";
            case BRAWN: return "Strength I";
            case PELAGIC: return "Dolphin's Grace & Conduit Power";
            case CORE: return "Health Boost";
            default: return "";
        }
    }
    
    private String getShardAbility2(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Instant smelting (offhand)";
            case BOLT: return "Auto Swift Sneak III leggings";
            case HADES: return "25% ignite on hit";
            case BRAWN: return "Auto Sharpness IV sword";
            case PELAGIC: return "Auto Depth Strider II boots";
            case CORE: return "Auto Protection III chestplate";
            default: return "";
        }
    }
    
    public void applyShardPassives(Player player) {
        OrbType shard = playerShards.get(player.getUniqueId());
        if (shard == null) return;
        
        // Remove all effects first
        player.removePotionEffect(PotionEffectType.HERO_OF_THE_VILLAGE);
        player.removePotionEffect(PotionEffectType.SPEED);
        player.removePotionEffect(PotionEffectType.HASTE);
        player.removePotionEffect(PotionEffectType.FIRE_RESISTANCE);
        player.removePotionEffect(PotionEffectType.STRENGTH);
        player.removePotionEffect(PotionEffectType.DOLPHINS_GRACE);
        player.removePotionEffect(PotionEffectType.CONDUIT_POWER);
        player.removePotionEffect(PotionEffectType.HEALTH_BOOST);
        
        // Apply new effects based on shard type
        switch (shard) {
            case PROSPERITY:
                player.addPotionEffect(new PotionEffect(PotionEffectType.HERO_OF_THE_VILLAGE, Integer.MAX_VALUE, 0, false, false));
                break;
            case BOLT:
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 0, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, Integer.MAX_VALUE, 0, false, false));
                break;
            case HADES:
                player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, false, false));
                break;
            case BRAWN:
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, Integer.MAX_VALUE, 0, false, false));
                break;
            case PELAGIC:
                player.addPotionEffect(new PotionEffect(PotionEffectType.DOLPHINS_GRACE, Integer.MAX_VALUE, 0, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.CONDUIT_POWER, Integer.MAX_VALUE, 0, false, false));
                break;
            case CORE:
                player.addPotionEffect(new PotionEffect(PotionEffectType.HEALTH_BOOST, Integer.MAX_VALUE, 0, false, false));
                break;
        }
    }
    
    public void applyArmorEnchantments(Player player) {
        OrbType shard = playerShards.get(player.getUniqueId());
        if (shard == null) return;
        
        switch (shard) {
            case BOLT:
                // Auto Swift Sneak III on leggings
                ItemStack leggings = player.getInventory().getLeggings();
                if (leggings != null && leggings.getType() != Material.AIR) {
                    leggings.addEnchantment(Enchantment.SWIFT_SNEAK, 3);
                }
                break;
            case BRAWN:
                // Auto Sharpness IV on sword
                ItemStack sword = player.getInventory().getItemInMainHand();
                if (sword != null && (sword.getType().name().contains("SWORD"))) {
                    sword.addEnchantment(Enchantment.SHARPNESS, 4);
                }
                break;
            case PELAGIC:
                // Auto Depth Strider II on boots
                ItemStack boots = player.getInventory().getBoots();
                if (boots != null && boots.getType() != Material.AIR) {
                    boots.addEnchantment(Enchantment.DEPTH_STRIDER, 2);
                }
                break;
            case CORE:
                // Auto Protection III on chestplate
                ItemStack chest = player.getInventory().getChestplate();
                if (chest != null && chest.getType() != Material.AIR) {
                    chest.addEnchantment(Enchantment.PROTECTION, 3);
                }
                break;
        }
    }
    
    public OrbType getPlayerShard(Player player) {
        return playerShards.get(player.getUniqueId());
    }
    
    public boolean hasShard(Player player) {
        return playerShards.containsKey(player.getUniqueId());
    }

    public void removeShard(Player player) {
        playerShards.remove(player.getUniqueId());
    }
}
