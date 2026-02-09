package com.orbplugin.commands;

import com.orbplugin.OrbPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class UpgradeCommand implements CommandExecutor {
    private final OrbPlugin plugin;
    
    public UpgradeCommand(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("orbplugin.admin")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return true;
        }
        
        if (args.length < 1) {
            sender.sendMessage("§cUsage: /upgrade <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage("§cPlayer not found!");
            return true;
        }
        
        // Give unified upgrader item
        ItemStack upgradeItem = new ItemStack(Material.NETHER_STAR);
        ItemMeta meta = upgradeItem.getItemMeta();
        meta.setDisplayName("§6Orb Upgrader");
        upgradeItem.setItemMeta(meta);
        target.getInventory().addItem(upgradeItem);
        sender.sendMessage("§aGave Orb Upgrader to " + target.getName());
        target.sendMessage("§aYou received an Orb Upgrader! Right-click to upgrade your Orb or Shard.");
        return true;
    }
}
