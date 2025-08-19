package me.vahoo.nofalldamageplugin.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ConfigLoader {

    private final JavaPlugin plugin;

    public ConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
        ensureDefaults();
    }

    public Settings loadSettings() {
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        boolean enabledGlobally = config.getBoolean("enabled", true);
        Set<String> disabledWorlds = new HashSet<>(config.getStringList("disabled-worlds"));

        return new Settings(enabledGlobally, disabledWorlds);
    }

    private void ensureDefaults() {
        FileConfiguration config = plugin.getConfig();
        boolean changed = false;

        if (!config.isSet("enabled")) {
            config.set("enabled", true);
            changed = true;
        }

        if (!config.isSet("disabled-worlds")) {
            config.set("disabled-worlds", Collections.emptyList());
            changed = true;
        }

        if (changed) {
            plugin.saveConfig();
        }
    }
}
