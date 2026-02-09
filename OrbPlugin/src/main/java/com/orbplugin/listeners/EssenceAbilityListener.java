package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class EssenceAbilityListener implements Listener {
    private final OrbPlugin plugin;
    
    public EssenceAbilityListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;
        
        Player attacker = (Player) event.getDamager();
        Player victim = (Player) event.getEntity();
        
        OrbType essence = plugin.getEssenceManager().getPlayerEssence(attacker);
        if (essence == null) return;
        
        if (!plugin.getCruxManager().hasEnoughCrux(attacker)) {
            return;
        }
        
        // Left-click ability triggers on hit
        String abilityKey = getLeftClickAbilityKey(essence);
        
        if (plugin.getCooldownManager().isOnCooldown(attacker, abilityKey)) {
            int remaining = plugin.getCooldownManager().getRemainingCooldown(attacker, abilityKey);
            attacker.sendMessage("§c⏰ Ability on cooldown: " + remaining + "s");
            return;
        }
        
        // Trigger appropriate essence ability
        switch (essence) {
            case PROSPERITY:
                plugin.getEssenceManager().activateScramble(attacker, victim);
                break;
            case BOLT:
                // Lightning Strikes is activated via right-click
                break;
            case HADES:
                // Hot Rocks is activated via right-click (projectile)
                break;
            case BRAWN:
                plugin.getEssenceManager().activateEnergySurge(attacker, victim);
                break;
            case PELAGIC:
                // Poseidon's Rain is activated via right-click
                break;
            case CORE:
                plugin.getEssenceManager().activateStarvationCurse(attacker, victim);
                break;
        }
    }
    
    private String getLeftClickAbilityKey(OrbType essence) {
        switch (essence) {
            case PROSPERITY: return "scramble";
            case BOLT: return "lightning_strikes";
            case HADES: return "hot_rocks";
            case BRAWN: return "energy_surge";
            case PELAGIC: return "poseidons_rain";
            case CORE: return "starvation_curse";
            default: return "";
        }
    }
}
