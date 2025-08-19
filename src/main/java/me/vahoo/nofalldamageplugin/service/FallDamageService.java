package me.vahoo.nofalldamageplugin.service;

import me.vahoo.nofalldamageplugin.config.Settings;

public class FallDamageService {

    private Settings settings;

    public FallDamageService(Settings settings) {
        this.settings = settings;
    }

    public void updateSettings(Settings newSettings) {
        this.settings = newSettings;
    }

    public boolean shouldCancelFallDamage(String world, boolean bypassPermission) {
        if (!settings.isEnabledGlobally()) return false;
        if (bypassPermission) return false;
        return !settings.getDisabledWorlds().contains(world);
    }
}
