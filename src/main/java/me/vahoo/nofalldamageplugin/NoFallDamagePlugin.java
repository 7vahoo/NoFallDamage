package me.vahoo.nofalldamageplugin;

import me.vahoo.nofalldamageplugin.commands.ReloadCommand;
import me.vahoo.nofalldamageplugin.config.ConfigLoader;
import me.vahoo.nofalldamageplugin.config.Settings;
import me.vahoo.nofalldamageplugin.listeners.FallDamageListener;
import me.vahoo.nofalldamageplugin.service.FallDamageService;
import org.bukkit.plugin.java.JavaPlugin;

public final class NoFallDamagePlugin extends JavaPlugin {

    private ConfigLoader configLoader;
    private Settings settings;
    private FallDamageService fallDamageService;

    @Override
    public void onEnable() {
        configLoader = new ConfigLoader(this);
        settings = configLoader.loadSettings();
        fallDamageService = new FallDamageService(settings);

        getCommand("nofalldamage").setExecutor(new ReloadCommand(this));
        getServer().getPluginManager().registerEvents(new FallDamageListener(fallDamageService), this);

        getLogger().info("NoFallDamage enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NoFallDamage disabled!");
    }

    public void reloadSettings() {
        settings = configLoader.loadSettings();
        fallDamageService.updateSettings(settings);
    }
}
