package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class UpgradeListener implements Listener {
    private final OrbPlugin plugin;
    
    public UpgradeListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onUpgradeAttempt(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && 
            event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        
        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        
        if (item == null) return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null || !meta.hasDisplayName()) return;

        String name = meta.getDisplayName();

        // Unified upgrader handling
        if (item.getType() == Material.NETHER_STAR && name.contains("Orb Upgrader")) {
            // If player has an orb and no shard -> Orb -> Shard
            OrbType orbType = plugin.getOrbManager().getPlayerOrb(player);
            OrbType shardType = plugin.getShardManager().getPlayerShard(player);

            if (orbType != null && shardType == null) {
                // Remove one orb item from inventory
                removeOneMatchingItem(player, itm -> {
                    if (itm == null) return false;
                    if (!itm.hasItemMeta()) return false;
                    return itm.getType() == orbType.getMaterial() &&
                        itm.getItemMeta().hasDisplayName() &&
                        itm.getItemMeta().getDisplayName().equals(orbType.getDisplayName());
                });

                // Upgrade the Orb to a Shard
                plugin.getShardManager().giveShard(player, orbType);

                // Remove orb state (it's now a shard)
                plugin.getOrbManager().setPlayerOrb(player, null);

                // Apply passive abilities
                plugin.getShardManager().applyShardPassives(player);
                plugin.getShardManager().applyArmorEnchantments(player);

                // Consume the upgrade item
                if (item.getAmount() > 1) {
                    item.setAmount(item.getAmount() - 1);
                } else {
                    player.getInventory().remove(item);
                }

                event.setCancelled(true);
                player.sendMessage("§a§lShard Upgrade Complete! Passive abilities are now active.");
                return;
            }

            // If player has a shard (and optionally an orb was removed earlier) -> Shard -> Essence
            if (plugin.getShardManager().hasShard(player)) {
                // Prevent double essence
                if (plugin.getEssenceManager().hasEssence(player)) {
                    player.sendMessage("§cYou've already upgraded to an Essence!");
                    return;
                }

                // Get shard type
                OrbType sType = plugin.getShardManager().getPlayerShard(player);
                if (sType == null) {
                    player.sendMessage("§cNo shard type found to upgrade.");
                    return;
                }

                // Remove one shard item from inventory
                removeOneMatchingItem(player, itm -> {
                    if (itm == null) return false;
                    if (!itm.hasItemMeta()) return false;
                    return itm.getType() == Material.PRISMARINE_SHARD &&
                        itm.getItemMeta().hasDisplayName() &&
                        itm.getItemMeta().getDisplayName().equals(sType.getColor() + sType.getShardName());
                });

                // Give essence item and register essence (keep shard state so passives remain)
                plugin.getEssenceManager().giveEssence(player, sType);

                // Consume the upgrade item
                if (item.getAmount() > 1) {
                    item.setAmount(item.getAmount() - 1);
                } else {
                    player.getInventory().remove(item);
                }

                event.setCancelled(true);
                player.sendMessage("§d§lEssence Upgrade Complete! You can now use your Essence abilities.");
                return;
            }
        }

    }

    private void removeOneMatchingItem(Player player, java.util.function.Predicate<ItemStack> predicate) {
        for (int i = 0; i < player.getInventory().getSize(); i++) {
            ItemStack itm = player.getInventory().getItem(i);
            if (predicate.test(itm)) {
                int amount = itm.getAmount();
                if (amount > 1) {
                    itm.setAmount(amount - 1);
                    player.getInventory().setItem(i, itm);
                } else {
                    player.getInventory().setItem(i, null);
                }
                return;
            }
        }
    }
}
