package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.Action;
import org.bukkit.util.Vector;

public class PlayerInteractListener implements Listener {
    private final OrbPlugin plugin;
    
    public PlayerInteractListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && 
            event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        
        Player player = event.getPlayer();
        OrbType essence = plugin.getEssenceManager().getPlayerEssence(player);
        
        if (essence == null) return;
        
        if (!plugin.getCruxManager().hasEnoughCrux(player)) {
            player.sendMessage("§c§lYour essence is broken! Defeat The Gist Sovereign to restore it.");
            return;
        }
        
        String abilityKey = getRightClickAbilityKey(essence);
        
        if (plugin.getCooldownManager().isOnCooldown(player, abilityKey)) {
            int remaining = plugin.getCooldownManager().getRemainingCooldown(player, abilityKey);
            player.sendMessage("§c⏰ Ability on cooldown: " + remaining + "s");
            return;
        }
        
        // Trigger appropriate essence ability
        switch (essence) {
            case PROSPERITY:
                plugin.getEssenceManager().activatePriceReduction(player);
                break;
            case BOLT:
                plugin.getEssenceManager().activateBoltDash(player);
                break;
            case HADES:
                plugin.getEssenceManager().activateVolcanicEruption(player);
                break;
            case BRAWN:
                // Dizzying Hex requires a target, handled separately
                player.sendMessage("§cYou must target a player to use Dizzying Hex!");
                break;
            case PELAGIC:
                if (abilityKey.equals("poseidons_soar")) {
                    plugin.getEssenceManager().activatePoseidonsSoar(player);
                } else {
                    // Handle riptide launches
                    int launches = plugin.getEssenceManager().getRiptideLaunches(player);
                    if (launches > 0) {
                        Vector direction = player.getLocation().getDirection().multiply(1.5);
                        player.setVelocity(direction);
                        plugin.getEssenceManager().useRiptideLaunch(player);
                        player.sendMessage("§b⚡ Riptide Launch! Remaining: " + 
                            plugin.getEssenceManager().getRiptideLaunches(player));
                    }
                }
                break;
            case CORE:
                plugin.getEssenceManager().activateImmortality(player);
                break;
        }
    }
    
    private String getRightClickAbilityKey(OrbType essence) {
        switch (essence) {
            case PROSPERITY: return "price_reduction";
            case BOLT: return "bolt_dash";
            case HADES: return "volcanic_eruption";
            case BRAWN: return "dizzying_hex";
            case PELAGIC: return "poseidons_soar";
            case CORE: return "immortality";
            default: return "";
        }
    }
}
