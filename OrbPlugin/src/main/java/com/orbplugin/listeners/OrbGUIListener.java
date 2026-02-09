package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class OrbGUIListener implements Listener {
    private final OrbPlugin plugin;
    
    public OrbGUIListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        
        String title = event.getView().getTitle();
        if (!title.equals(ChatColor.GOLD + "Rolling Orb")) return;
        
        event.setCancelled(true);
        
        Player player = (Player) event.getWhoClicked();
        ItemStack clicked = event.getCurrentItem();
        
        if (clicked == null || !clicked.hasItemMeta()) return;
        
        String itemName = ChatColor.stripColor(clicked.getItemMeta().getDisplayName());
        
        // Match clicked item to orb type
        for (OrbType type : OrbType.values()) {
            if (itemName.contains(type.name().substring(0, 1) + type.name().substring(1).toLowerCase())) {
                plugin.getOrbManager().giveOrbToPlayer(player, type);
                player.sendMessage("§a§l✓ You rolled the " + type.getDisplayName() + "§a§l!");
                return;
            }
        }
    }
}
