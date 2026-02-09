package com.orbplugin.commands;

import com.orbplugin.OrbPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class OrbGUICommand implements CommandExecutor {
    private final OrbPlugin plugin;
    
    public OrbGUICommand(OrbPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (plugin.getOrbManager().hasRolledOrb(player)) {
            player.sendMessage("§cYou have already rolled an orb!");
            return true;
        }
        
        plugin.getOrbManager().openOrbSelectionGUI(player);
        return true;
    }
}
