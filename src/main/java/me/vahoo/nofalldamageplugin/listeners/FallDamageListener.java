package me.vahoo.nofalldamageplugin.listeners;

import me.vahoo.nofalldamageplugin.NoFallDamagePlugin;
import me.vahoo.nofalldamageplugin.service.DamageType;
import me.vahoo.nofalldamageplugin.service.FallDamageService;
import me.vahoo.nofalldamageplugin.utils.MessageUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class FallDamageListener implements Listener {

    private final NoFallDamagePlugin plugin;
    private final FallDamageService service;

    public FallDamageListener(NoFallDamagePlugin plugin, FallDamageService service) {
        this.plugin = plugin;
        this.service = service;
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player player)) return;

        DamageType type = switch (e.getCause()) {
            case FALL -> DamageType.FALL;
            case FIRE -> DamageType.FIRE;
            case LAVA -> DamageType.LAVA;
            case DROWNING -> DamageType.DROWNING;
            default -> null;
        };

        if (type == null) return;

        if (service.shouldCancelDamage(player, type)) {
            e.setCancelled(true);
            String template = plugin.getSettings().getMessages().getOrDefault("damage-cancelled", "{type} damage cancelled!");
            MessageUtils.sendDamageCancelled(player, template, type.name());
            service.logDamageCancelled(player);
        }
    }
}
