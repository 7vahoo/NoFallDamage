package me.vahoo.nofalldamageplugin.service;

import me.vahoo.nofalldamageplugin.config.FallDamageConfig;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FallDamageService {

    private FallDamageConfig config;
    private Set<DamageType> disabledDamageTypes;
    private final Map<UUID, Integer> cancelledDamageCount = new ConcurrentHashMap<>();

    public FallDamageService(FallDamageConfig config, Set<DamageType> disabledDamageTypes) {
        this.config = config;
        this.disabledDamageTypes = disabledDamageTypes;
    }

    public boolean shouldCancelDamage(Player player, DamageType type) {
        if (!disabledDamageTypes.contains(type)) return false;
        if (!config.isEnabledGlobally()) return false;
        if (config.hasBypassPermission(player)) return false;
        return !config.isWorldDisabled(player.getWorld().getName());
    }

    public void logDamageCancelled(Player player) {
        cancelledDamageCount.merge(player.getUniqueId(), 1, Integer::sum);
    }

    public int getCancelledCount(UUID uuid) {
        return cancelledDamageCount.getOrDefault(uuid, 0);
    }

    public void updateConfig(FallDamageConfig newConfig, Set<DamageType> disabledDamageTypes) {
        this.config = newConfig;
        this.disabledDamageTypes = disabledDamageTypes;
    }
}
