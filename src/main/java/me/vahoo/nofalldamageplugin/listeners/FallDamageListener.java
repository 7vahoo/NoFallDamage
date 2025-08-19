package me.vahoo.nofalldamageplugin.listeners;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class FallDamageListener implements Listener {

    private final NoFallDamagePlugin plugin;

    public FallDamageListener(NoFallDamagePlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent e) {
        if (e.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        if (!(e.getEntity() instanceof Player player)) return;

        if (!plugin.isEnabledGlobally()) return;

        if (player.hasPermission("nofalldamage.bypass")) return;

        String worldName = player.getWorld().getName();
        if (!plugin.getDisabledWorlds().contains(worldName)) {
            e.setCancelled(true);
        }
    }
}
