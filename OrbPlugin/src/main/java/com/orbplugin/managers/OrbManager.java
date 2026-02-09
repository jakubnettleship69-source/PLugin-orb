package com.orbplugin.managers;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

public class OrbManager {
    private final OrbPlugin plugin;
    private final Map<UUID, OrbType> playerOrbs;
    private final Set<UUID> hasRolledOrb;
    
    public OrbManager(OrbPlugin plugin) {
        this.plugin = plugin;
        this.playerOrbs = new HashMap<>();
        this.hasRolledOrb = new HashSet<>();
    }
    
    public void openOrbSelectionGUI(Player player) {
        Inventory gui = Bukkit.createInventory(null, 27, ChatColor.GOLD + "Rolling Orb");
        
        // Place orb items in the GUI
        int[] slots = {10, 11, 12, 13, 14, 15, 16};
        OrbType[] orbs = OrbType.values();
        
        for (int i = 0; i < orbs.length; i++) {
            ItemStack orbItem = createOrbItem(orbs[i]);
            gui.setItem(slots[i], orbItem);
        }
        
        player.openInventory(gui);
    }
    
    private ItemStack createOrbItem(OrbType type) {
        ItemStack item = new ItemStack(type.getMaterial());
        ItemMeta meta = item.getItemMeta();
        
        meta.setDisplayName(type.getDisplayName());
        
        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.GRAY + type.getDescription());
        lore.add("");
        lore.add(ChatColor.YELLOW + "Click to select this orb!");
        
        meta.setLore(lore);
        item.setItemMeta(meta);
        // mark as soulbound
        com.orbplugin.utils.ItemUtils.setSoulbound(item, plugin);
        
        return item;
    }
    
    public void giveOrbToPlayer(Player player, OrbType type) {
        playerOrbs.put(player.getUniqueId(), type);
        hasRolledOrb.add(player.getUniqueId());
        
        ItemStack orbItem = new ItemStack(Material.NETHER_STAR);
        ItemMeta meta = orbItem.getItemMeta();
        
        meta.setDisplayName(type.getDisplayName());
        
        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.GRAY + "This is your orb!");
        lore.add(ChatColor.GRAY + "Use an Upgrade Item to convert it to a Shard.");
        lore.add("");
        lore.add(ChatColor.GOLD + "Right-click for Side Ability 1");
        lore.add(ChatColor.GOLD + "Left-click / Hit for Side Ability 2");
        
        meta.setLore(lore);
        orbItem.setItemMeta(meta);
        
        player.getInventory().addItem(orbItem);
        player.sendMessage(ChatColor.GREEN + "You have received the " + type.getDisplayName() + ChatColor.GREEN + "!");
        player.closeInventory();
    }
    
    public boolean hasRolledOrb(Player player) {
        return hasRolledOrb.contains(player.getUniqueId());
    }
    
    public OrbType getPlayerOrb(Player player) {
        return playerOrbs.get(player.getUniqueId());
    }
    
    public void setPlayerOrb(Player player, OrbType type) {
        playerOrbs.put(player.getUniqueId(), type);
    }
}
