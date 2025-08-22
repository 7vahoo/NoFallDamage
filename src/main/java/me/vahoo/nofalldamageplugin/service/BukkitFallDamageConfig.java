package me.vahoo.nofalldamageplugin.service;

import me.vahoo.nofalldamageplugin.config.FallDamageConfig;
import me.vahoo.nofalldamageplugin.config.Settings;
import org.bukkit.entity.Player;

public class BukkitFallDamageConfig implements FallDamageConfig {

    private final Settings settings;

    public BukkitFallDamageConfig(Settings settings) {
        this.settings = settings;
    }

    @Override
    public boolean isEnabledGlobally() {
        return settings.isEnabledGlobally();
    }

    @Override
    public boolean isWorldDisabled(String world) {
        return settings.isWorldDisabled(world);
    }

    @Override
    public boolean hasBypassPermission(Player player) {
        return player.hasPermission("nofalldamage.bypass");
    }
}
