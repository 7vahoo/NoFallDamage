
package me.vahoo.nofalldamageplugin.config;

import me.vahoo.nofalldamageplugin.service.DamageType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class ConfigLoader {

    private final JavaPlugin plugin;

    public ConfigLoader(JavaPlugin plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
    }

    public Settings loadSettings() {
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        boolean enabledGlobally = config.getBoolean("enabled", true);
        Set<String> disabledWorlds = new HashSet<>(config.getStringList("disabled-worlds"));

        Set<DamageType> disabledDamageTypes = EnumSet.noneOf(DamageType.class);
        for (String type : config.getStringList("disabled-damage-types")) {
            try {
                disabledDamageTypes.add(DamageType.valueOf(type.toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException ex) {
                plugin.getLogger().warning("Unknown damage type in config: " + type);
            }
        }

        Map<String, String> messages = new HashMap<>();
        ConfigurationSection section = config.getConfigurationSection("messages");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                messages.put(key, config.getString("messages." + key, ""));
            }
        }

        return new Settings(enabledGlobally, disabledWorlds, disabledDamageTypes, messages);
    }
}
