package me.vahoo.nofalldamageplugin.commands;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import me.vahoo.nofalldamageplugin.service.FallDamageService;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class StatsCommand implements CommandExecutor {

    private final NoFallDamagePlugin plugin;

    public StatsCommand(NoFallDamagePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) return true;

        FallDamageService service = plugin.getFallDamageService();
        int cancelled = service.getCancelledCount(player.getUniqueId());

        player.sendMessage("Cancelled falls: " + cancelled);
        return true;
    }
}
