package com.orbplugin;

import com.orbplugin.commands.CruxCommand;
import com.orbplugin.commands.EssenceCommand;
import com.orbplugin.commands.OrbGUICommand;
import com.orbplugin.commands.UpgradeCommand;
import com.orbplugin.listeners.*;
import com.orbplugin.managers.*;
import org.bukkit.NamespacedKey;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.plugin.java.JavaPlugin;

public class OrbPlugin extends JavaPlugin {
    
    private static OrbPlugin instance;
    private CruxManager cruxManager;
    private OrbManager orbManager;
    private ShardManager shardManager;
    private EssenceManager essenceManager;
    private CooldownManager cooldownManager;
    
    @Override
    public void onEnable() {
        instance = this;
        
        // Initialize managers
        cruxManager = new CruxManager(this);
        orbManager = new OrbManager(this);
        shardManager = new ShardManager(this);
        essenceManager = new EssenceManager(this);
        cooldownManager = new CooldownManager();
        
        // Register commands
        getCommand("orbgui").setExecutor(new OrbGUICommand(this));
        getCommand("essence").setExecutor(new EssenceCommand(this));
        getCommand("crux").setExecutor(new CruxCommand(this));
        getCommand("upgrade").setExecutor(new UpgradeCommand(this));
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerDeathListener(this), this);
        getServer().getPluginManager().registerEvents(new OrbGUIListener(this), this);
        getServer().getPluginManager().registerEvents(new UpgradeListener(this), this);
        getServer().getPluginManager().registerEvents(new ShardPassiveListener(this), this);
        getServer().getPluginManager().registerEvents(new EssenceAbilityListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerInteractListener(this), this);
        getServer().getPluginManager().registerEvents(new EntityDamageListener(this), this);
        getServer().getPluginManager().registerEvents(new com.orbplugin.listeners.SoulboundListener(this), this);
        
        // Register crafting recipe for Orb Upgrader
        try {
            NamespacedKey recipeKey = new NamespacedKey(this, "orb_upgrader");

            // Result item
            ItemStack result = new ItemStack(Material.NETHER_STAR);
            ItemMeta rmeta = result.getItemMeta();
            rmeta.setDisplayName("§6Orb Upgrader");
            result.setItemMeta(rmeta);

            ShapedRecipe recipe = new ShapedRecipe(recipeKey, result);
            recipe.shape("NDN", "GKG", "NDN");
            recipe.setIngredient('N', Material.NETHERITE_SCRAP);
            recipe.setIngredient('D', Material.DIAMOND_BLOCK);
            recipe.setIngredient('G', Material.GOLDEN_APPLE);

            // Exact choice for the Ominous Trial Key (use TRIPWIRE_HOOK named accordingly)
            ItemStack keyItem = new ItemStack(Material.TRIPWIRE_HOOK);
            ItemMeta kmeta = keyItem.getItemMeta();
            kmeta.setDisplayName("§5Ominous Trial Key");
            keyItem.setItemMeta(kmeta);

            recipe.setIngredient('K', new RecipeChoice.ExactChoice(keyItem));

            getServer().addRecipe(recipe);
        } catch (Exception e) {
            getLogger().warning("Failed to register orb upgrader recipe: " + e.getMessage());
        }

        getLogger().info("OrbPlugin has been enabled!");
    }
    
    @Override
    public void onDisable() {
        if (cruxManager != null) {
            cruxManager.saveAll();
        }
        getLogger().info("OrbPlugin has been disabled!");
    }
    
    public static OrbPlugin getInstance() {
        return instance;
    }
    
    public CruxManager getCruxManager() {
        return cruxManager;
    }
    
    public OrbManager getOrbManager() {
        return orbManager;
    }
    
    public ShardManager getShardManager() {
        return shardManager;
    }
    
    public EssenceManager getEssenceManager() {
        return essenceManager;
    }
    
    public CooldownManager getCooldownManager() {
        return cooldownManager;
    }
}
