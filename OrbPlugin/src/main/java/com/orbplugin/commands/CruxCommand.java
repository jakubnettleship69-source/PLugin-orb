package com.orbplugin.commands;

import com.orbplugin.OrbPlugin;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CruxCommand implements CommandExecutor {
    private final OrbPlugin plugin;
    
    public CruxCommand(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§cConsole must specify a player!");
                return true;
            }
            
            Player player = (Player) sender;
            int crux = plugin.getCruxManager().getCrux(player);
            player.sendMessage("§6Your Crux Multipliers: §e" + crux + "§6/§e10");
            return true;
        }
        
        // Admin commands
        if (!sender.hasPermission("orbplugin.admin")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return true;
        }
        
        if (args.length < 3) {
            sender.sendMessage("§cUsage: /crux <player> <set|add|remove> <amount>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage("§cPlayer not found!");
            return true;
        }
        
        String action = args[1].toLowerCase();
        int amount;
        
        try {
            amount = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid amount!");
            return true;
        }
        
        switch (action) {
            case "set":
                plugin.getCruxManager().setCrux(target, amount);
                sender.sendMessage("§aSet " + target.getName() + "'s Crux to " + amount);
                target.sendMessage("§aYour Crux has been set to " + amount);
                break;
            case "add":
                plugin.getCruxManager().addCrux(target, amount);
                sender.sendMessage("§aAdded " + amount + " Crux to " + target.getName());
                target.sendMessage("§a+" + amount + " Crux Multipliers!");
                break;
            case "remove":
                plugin.getCruxManager().removeCrux(target, amount);
                sender.sendMessage("§aRemoved " + amount + " Crux from " + target.getName());
                target.sendMessage("§c-" + amount + " Crux Multipliers!");
                break;
            default:
                sender.sendMessage("§cUsage: /crux <player> <set|add|remove> <amount>");
                break;
        }
        
        return true;
    }
}
