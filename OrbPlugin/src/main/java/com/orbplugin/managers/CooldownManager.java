package com.orbplugin.managers;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CooldownManager {
    private final Map<UUID, Map<String, Long>> cooldowns;
    
    public CooldownManager() {
        this.cooldowns = new HashMap<>();
    }
    
    public void setCooldown(Player player, String ability, int seconds) {
        UUID uuid = player.getUniqueId();
        cooldowns.putIfAbsent(uuid, new HashMap<>());
        cooldowns.get(uuid).put(ability, System.currentTimeMillis() + (seconds * 1000L));
    }
    
    public boolean isOnCooldown(Player player, String ability) {
        UUID uuid = player.getUniqueId();
        if (!cooldowns.containsKey(uuid)) return false;
        if (!cooldowns.get(uuid).containsKey(ability)) return false;
        
        return cooldowns.get(uuid).get(ability) > System.currentTimeMillis();
    }
    
    public int getRemainingCooldown(Player player, String ability) {
        UUID uuid = player.getUniqueId();
        if (!cooldowns.containsKey(uuid)) return 0;
        if (!cooldowns.get(uuid).containsKey(ability)) return 0;
        
        long remaining = cooldowns.get(uuid).get(ability) - System.currentTimeMillis();
        return remaining > 0 ? (int) (remaining / 1000) : 0;
    }
    
    public void removeCooldown(Player player, String ability) {
        UUID uuid = player.getUniqueId();
        if (cooldowns.containsKey(uuid)) {
            cooldowns.get(uuid).remove(ability);
        }
    }
    
    public void clearAllCooldowns(Player player) {
        cooldowns.remove(player.getUniqueId());
    }
}
