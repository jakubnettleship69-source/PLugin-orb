package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Random;

public class ShardPassiveListener implements Listener {
    private final OrbPlugin plugin;
    private final Random random = new Random();
    
    public ShardPassiveListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onItemHeldChange(PlayerItemHeldEvent event) {
        Player player = event.getPlayer();
        
        // Reapply passives when switching items
        new BukkitRunnable() {
            @Override
            public void run() {
                if (plugin.getShardManager().hasShard(player)) {
                    plugin.getShardManager().applyShardPassives(player);
                    plugin.getShardManager().applyArmorEnchantments(player);
                }
            }
        }.runTaskLater(plugin, 1L);
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();
        
        // Reapply enchantments when armor changes
        new BukkitRunnable() {
            @Override
            public void run() {
                if (plugin.getShardManager().hasShard(player)) {
                    plugin.getShardManager().applyArmorEnchantments(player);
                }
            }
        }.runTaskLater(plugin, 1L);
    }
    
    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;
        
        Player attacker = (Player) event.getDamager();
        Player victim = (Player) event.getEntity();
        
        OrbType shard = plugin.getShardManager().getPlayerShard(attacker);
        if (shard == null) return;
        
        // Hades Shard: 25% chance to ignite
        if (shard == OrbType.HADES) {
            if (random.nextDouble() < 0.25) {
                victim.setFireTicks(100);
                attacker.sendMessage("§c🔥 Ignited " + victim.getName() + "!");
            }
        }
    }
    
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();
        OrbType shard = plugin.getShardManager().getPlayerShard(player);
        
        if (shard != OrbType.PROSPERITY) return;
        
        // Check if player has smeltable item in offhand
        ItemStack offhand = player.getInventory().getItemInOffHand();
        if (offhand == null || offhand.getType() == Material.AIR) return;
        
        Material smeltedVersion = getSmeltedVersion(offhand.getType());
        if (smeltedVersion != null) {
            offhand.setType(smeltedVersion);
            player.sendMessage("§a✨ Auto-smelted!");
        }
    }
    
    private Material getSmeltedVersion(Material raw) {
        switch (raw) {
            case RAW_IRON: return Material.IRON_INGOT;
            case RAW_GOLD: return Material.GOLD_INGOT;
            case RAW_COPPER: return Material.COPPER_INGOT;
            case COBBLESTONE: return Material.STONE;
            case SAND: return Material.GLASS;
            case CLAY_BALL: return Material.BRICK;
            case BEEF: return Material.COOKED_BEEF;
            case PORKCHOP: return Material.COOKED_PORKCHOP;
            case CHICKEN: return Material.COOKED_CHICKEN;
            case MUTTON: return Material.COOKED_MUTTON;
            case RABBIT: return Material.COOKED_RABBIT;
            case COD: return Material.COOKED_COD;
            case SALMON: return Material.COOKED_SALMON;
            case POTATO: return Material.BAKED_POTATO;
            case KELP: return Material.DRIED_KELP;
            default: return null;
        }
    }
}
