package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerJoinListener implements Listener {
    private final OrbPlugin plugin;
    
    public PlayerJoinListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        // Check if player has rolled an orb
        if (!plugin.getOrbManager().hasRolledOrb(player)) {
            // Delay opening GUI slightly to ensure player is fully loaded
            new BukkitRunnable() {
                @Override
                public void run() {
                    plugin.getOrbManager().openOrbSelectionGUI(player);
                    player.sendMessage("§6§l⭐ Welcome! Choose your Orb! ⭐");
                }
            }.runTaskLater(plugin, 20L); // 1 second delay
        }
        
        // Initialize Crux if first time
        if (plugin.getCruxManager().getCrux(player) == 0) {
            plugin.getCruxManager().setCrux(player, 5);
        }
        
        // Apply shard passives if they have one
        if (plugin.getShardManager().hasShard(player)) {
            plugin.getShardManager().applyShardPassives(player);
        }
    }
}
