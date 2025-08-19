package me.vahoo.nofalldamageplugin.commands;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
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
            sender.sendMessage(Component.text("You don't have permission!").color(NamedTextColor.RED));
            return true;
        }

        // проверка аргументов
        if (args.length > 0 && !args[0].equalsIgnoreCase("reload")) {
            sender.sendMessage(Component.text("Usage: /nofalldamage reload").color(NamedTextColor.RED));
            return true;
        }

        plugin.reloadSettings();
        sender.sendMessage(Component.text("Config successfully reloaded!").color(NamedTextColor.GREEN));

        String name = (sender instanceof org.bukkit.entity.Player p) ? p.getName() : "Console";
        plugin.getLogger().info("[ReloadCommand] " + name + " reloaded the plugin config.");

        return true;
    }
}
