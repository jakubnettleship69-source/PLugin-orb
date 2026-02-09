package com.orbplugin.listeners;

import com.orbplugin.OrbPlugin;
import com.orbplugin.utils.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class SoulboundListener implements Listener {
    private final OrbPlugin plugin;
    private final Map<UUID, List<ItemStack>> savedOnDeath = new HashMap<>();

    public SoulboundListener(OrbPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDrop(PlayerDropItemEvent event) {
        ItemStack item = event.getItemDrop().getItemStack();
        if (ItemUtils.isSoulbound(item, plugin)) {
            event.setCancelled(true);
            event.getPlayer().sendMessage("§cThis item is soulbound and cannot be dropped.");
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        ItemStack current = event.getCurrentItem();
        ItemStack cursor = event.getCursor();

        // Prevent shift-clicking soulbound items from player inventory into containers
        if (event.isShiftClick()) {
            if (ItemUtils.isSoulbound(current, plugin)) {
                // If shift-clicking from player inventory to container, cancel
                if (event.getClickedInventory() != null && event.getClickedInventory().equals(event.getView().getBottomInventory())) {
                    event.setCancelled(true);
                    return;
                }
            }
        }

        // Prevent placing soulbound items into top inventory (containers)
        if (ItemUtils.isSoulbound(cursor, plugin)) {
            if (event.getClickedInventory() != null && !event.getClickedInventory().equals(event.getView().getBottomInventory())) {
                event.setCancelled(true);
                return;
            }
        }

        // Prevent taking soulbound items out of container into player inventory
        if (ItemUtils.isSoulbound(current, plugin)) {
            if (event.getClickedInventory() != null && !event.getClickedInventory().equals(event.getView().getTopInventory())) {
                // current is in player's inventory - allow actions within player inventory
            } else {
                // current is in top inventory (container) - prevent moving to player
                event.setCancelled(true);
                return;
            }
        }
    }

    @EventHandler
    public void onInventoryMove(InventoryMoveItemEvent event) {
        if (ItemUtils.isSoulbound(event.getItem(), plugin)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player p = event.getEntity();
        List<ItemStack> kept = new ArrayList<>();
        Iterator<ItemStack> it = event.getDrops().iterator();
        while (it.hasNext()) {
            ItemStack drop = it.next();
            if (ItemUtils.isSoulbound(drop, plugin)) {
                kept.add(drop);
                it.remove();
            }
        }
        if (!kept.isEmpty()) {
            savedOnDeath.put(p.getUniqueId(), kept);
        }
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player p = event.getPlayer();
        List<ItemStack> kept = savedOnDeath.remove(p.getUniqueId());
        if (kept != null && !kept.isEmpty()) {
            for (ItemStack itm : kept) {
                p.getInventory().addItem(itm);
            }
        }
    }
}
