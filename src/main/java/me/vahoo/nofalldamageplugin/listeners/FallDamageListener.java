package me.vahoo.nofalldamageplugin.listeners;

import me.vahoo.nofalldamageplugin.service.FallDamageService;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class FallDamageListener implements Listener {

    private final FallDamageService service;

    public FallDamageListener(FallDamageService service) {
        this.service = service;
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onFallDamage(EntityDamageEvent e) {
        if (e.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        if (!(e.getEntity() instanceof Player player)) return;

        boolean cancel = service.shouldCancelFallDamage(
                player.getWorld().getName(),
                player.hasPermission("nofalldamage.bypass")
        );

        if (cancel) {
            e.setCancelled(true);
            player.sendActionBar(Component.text("Fall damage cancelled!").color(NamedTextColor.GREEN));
        }
    }
}