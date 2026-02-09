package com.orbplugin.managers;

import com.orbplugin.OrbPlugin;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CruxManager {
    private final OrbPlugin plugin;
    private final Map<UUID, Integer> cruxMultipliers;
    private File dataFile;
    private FileConfiguration dataConfig;
    
    public static final int MAX_CRUX = 10;
    public static final int MIN_CRUX = 0;
    public static final int STARTING_CRUX = 5;
    public static final int RESTORED_CRUX = 3;
    
    public CruxManager(OrbPlugin plugin) {
        this.plugin = plugin;
        this.cruxMultipliers = new HashMap<>();
        loadData();
    }
    
    private void loadData() {
        dataFile = new File(plugin.getDataFolder(), "crux_data.yml");
        if (!dataFile.exists()) {
            plugin.getDataFolder().mkdirs();
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        dataConfig = YamlConfiguration.loadConfiguration(dataFile);
        
        // Load all stored crux values
        if (dataConfig.contains("crux")) {
            for (String key : dataConfig.getConfigurationSection("crux").getKeys(false)) {
                UUID uuid = UUID.fromString(key);
                int value = dataConfig.getInt("crux." + key);
                cruxMultipliers.put(uuid, value);
            }
        }
    }
    
    public void saveAll() {
        for (Map.Entry<UUID, Integer> entry : cruxMultipliers.entrySet()) {
            dataConfig.set("crux." + entry.getKey().toString(), entry.getValue());
        }
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public int getCrux(Player player) {
        return cruxMultipliers.getOrDefault(player.getUniqueId(), STARTING_CRUX);
    }
    
    public void setCrux(Player player, int amount) {
        amount = Math.max(MIN_CRUX, Math.min(MAX_CRUX, amount));
        cruxMultipliers.put(player.getUniqueId(), amount);
        saveAll();
    }
    
    public void addCrux(Player player, int amount) {
        int current = getCrux(player);
        setCrux(player, current + amount);
    }
    
    public void removeCrux(Player player, int amount) {
        int current = getCrux(player);
        int newAmount = current - amount;
        setCrux(player, newAmount);
        
        // Check if essence is broken
        if (newAmount <= 0) {
            onEssenceBroken(player);
        }
    }
    
    private void onEssenceBroken(Player player) {
        player.sendMessage("§c§lYour Essence has been broken!");
        player.sendMessage("§7You must defeat The Gist Sovereign to restore it.");
        // Send player to Gist dimension
        // This would require additional dimension implementation
    }
    
    public void restoreEssence(Player player) {
        setCrux(player, RESTORED_CRUX);
        player.sendMessage("§a§lYour Essence has been restored!");
        player.sendMessage("§7Your Crux Multipliers have been set to " + RESTORED_CRUX);
    }
    
    public boolean hasEnoughCrux(Player player) {
        return getCrux(player) > 0;
    }
}
