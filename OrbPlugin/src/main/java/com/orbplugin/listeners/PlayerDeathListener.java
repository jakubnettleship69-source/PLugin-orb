package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {
    private final OrbPlugin plugin;
    
    public PlayerDeathListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        
        // Victim loses 1 Crux
        int victimCrux = plugin.getCruxManager().getCrux(victim);
        plugin.getCruxManager().removeCrux(victim, 1);
        
        victim.sendMessage("§c-1 Crux Multiplier");
        victim.sendMessage("§7Crux: " + victimCrux + " → " + plugin.getCruxManager().getCrux(victim));
        
        if (plugin.getCruxManager().getCrux(victim) == 0) {
            victim.sendMessage("§4§l⚠ YOUR ESSENCE IS BROKEN!");
            victim.sendMessage("§7Defeat The Gist Sovereign to restore it.");
        }
        
        // Killer gains 1 Crux (if they aren't at 0)
        if (killer != null) {
            int killerCrux = plugin.getCruxManager().getCrux(killer);
            
            if (killerCrux > 0) {
                plugin.getCruxManager().addCrux(killer, 1);
                killer.sendMessage("§a+1 Crux Multiplier");
                killer.sendMessage("§7Crux: " + killerCrux + " → " + plugin.getCruxManager().getCrux(killer));
            } else {
                killer.sendMessage("§c§lYour essence is broken! You cannot gain Crux.");
            }
        }
    }
}
