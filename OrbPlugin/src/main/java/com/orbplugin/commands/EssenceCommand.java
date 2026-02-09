package com.orbplugin.commands;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EssenceCommand implements CommandExecutor {
    private final OrbPlugin plugin;
    
    public EssenceCommand(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (args.length == 0) {
            player.sendMessage("§6=== Essence Info ===");
            
            OrbType orb = plugin.getOrbManager().getPlayerOrb(player);
            OrbType shard = plugin.getShardManager().getPlayerShard(player);
            OrbType essence = plugin.getEssenceManager().getPlayerEssence(player);
            int crux = plugin.getCruxManager().getCrux(player);
            
            if (orb != null) {
                player.sendMessage("§7Orb: " + orb.getDisplayName());
            }
            if (shard != null) {
                player.sendMessage("§7Shard: " + shard.getColor() + shard.getShardName());
            }
            if (essence != null) {
                player.sendMessage("§7Essence: " + essence.getColor() + essence.getEssenceName());
            }
            
            player.sendMessage("§7Crux Multipliers: §e" + crux + "§7/§e10");
            
            if (crux == 0) {
                player.sendMessage("§c⚠ Your essence is BROKEN!");
            }
            
            return true;
        }
        
        String subCommand = args[0].toLowerCase();
        
        if (subCommand.equals("info")) {
            return onCommand(sender, command, label, new String[0]);
        }
        
        if (subCommand.equals("reset") && player.hasPermission("orbplugin.admin")) {
            plugin.getOrbManager().setPlayerOrb(player, null);
            plugin.getCruxManager().setCrux(player, 5);
            player.sendMessage("§aYour essence has been reset!");
            return true;
        }
        
        player.sendMessage("§cUsage: /essence [info|reset]");
        return true;
    }
}
