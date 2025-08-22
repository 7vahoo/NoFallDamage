package me.vahoo.nofalldamageplugin.commands;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import me.vahoo.nofalldamageplugin.utils.MessageUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ReloadCommand implements CommandExecutor {

    private final NoFallDamagePlugin plugin;

    public ReloadCommand(NoFallDamagePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("nofalldamage.reload")) {
            sendMessage(sender, plugin.getSettings().getMessages().getOrDefault(
                    "no-permission",
                    "You don't have permission!"
            ));
            return true;
        }

        plugin.reloadSettings();
        sendMessage(sender, plugin.getSettings().getMessages().getOrDefault(
                "reload-success",
                "Config successfully reloaded!"
        ));

        plugin.getLogger().info("[Reload] " +
                (sender instanceof Player p ? p.getName() : "Console") + " reloaded the config.");
        return true;
    }

    private void sendMessage(CommandSender sender, String msg) {
        if (sender instanceof Player p) {
            MessageUtils.sendActionBar(p, msg);
        } else {
            plugin.getLogger().info(msg);
        }
    }
}
