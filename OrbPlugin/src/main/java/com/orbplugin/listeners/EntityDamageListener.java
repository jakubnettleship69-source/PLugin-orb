package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class EntityDamageListener implements Listener {
    private final OrbPlugin plugin;
    
    public EntityDamageListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        
        Player player = (Player) event.getEntity();
        
        // Check if player has Immortality active (Core Essence)
        // This is detected by Resistance 255
        if (player.hasPotionEffect(org.bukkit.potion.PotionEffectType.RESISTANCE)) {
            if (player.getPotionEffect(org.bukkit.potion.PotionEffectType.RESISTANCE).getAmplifier() == 255) {
                event.setCancelled(true);
                return;
            }
        }
    }
}
