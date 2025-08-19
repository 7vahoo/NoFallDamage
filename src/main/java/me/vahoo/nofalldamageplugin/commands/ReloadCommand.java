package me.vahoo.nofalldamageplugin.commands;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ReloadCommand implements CommandExecutor {

    private final NoFallDamagePlugin plugin;

    public ReloadCommand(NoFallDamagePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("nofalldamage.reload")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission!");
            return true;
        }

        plugin.reloadConfig();

        sender.sendMessage(ChatColor.GREEN + "Config successfully reloaded!");
        plugin.getLogger().info(sender.getName() + " reloaded the plugin config.");

        return true;
    }
}
