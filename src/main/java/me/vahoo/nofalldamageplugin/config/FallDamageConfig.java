package me.vahoo.nofalldamageplugin.config;

import org.bukkit.entity.Player;

public interface FallDamageConfig {
    boolean isEnabledGlobally();
    boolean isWorldDisabled(String world);
    boolean hasBypassPermission(Player player);
}
