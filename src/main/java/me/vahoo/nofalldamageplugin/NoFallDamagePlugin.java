package me.vahoo.nofalldamageplugin;

import me.vahoo.nofalldamageplugin.commands.ReloadCommand;
import me.vahoo.nofalldamageplugin.commands.StatsCommand;
import me.vahoo.nofalldamageplugin.config.ConfigLoader;
import me.vahoo.nofalldamageplugin.config.FallDamageConfig;
import me.vahoo.nofalldamageplugin.config.Settings;
import me.vahoo.nofalldamageplugin.listeners.FallDamageListener;
import me.vahoo.nofalldamageplugin.service.BukkitFallDamageConfig;
import me.vahoo.nofalldamageplugin.service.FallDamageService;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public final class NoFallDamagePlugin extends JavaPlugin {

    private ConfigLoader configLoader;
    private Settings settings;
    private FallDamageService fallDamageService;

    @Override
    public void onEnable() {

        this.configLoader = new ConfigLoader(this);
        this.settings = configLoader.loadSettings();

        FallDamageConfig configAdapter = new BukkitFallDamageConfig(settings);
        this.fallDamageService = new FallDamageService(configAdapter, settings.getDisabledDamageTypes());

        registerCommand("nofalldamage_reload", new ReloadCommand(this));
        registerCommand("nofalldamage_stats", new StatsCommand(this));

        getServer().getPluginManager().registerEvents(new FallDamageListener(this, fallDamageService), this);

        getLogger().info("NoFallDamage enabled!");
    }

    private void registerCommand(String name, CommandExecutor executor) {
        if (getCommand(name) != null) {
            getCommand(name).setExecutor(executor);
        } else {
            getLogger().severe("Command '" + name + "' is missing from plugin.yml");
        }
    }

    @Override
    public void onDisable() {
        getLogger().info("NoFallDamage disabled!");
    }

    public void reloadSettings() {
        this.settings = configLoader.loadSettings();
        FallDamageConfig configAdapter = new BukkitFallDamageConfig(settings);
        fallDamageService.updateConfig(configAdapter, settings.getDisabledDamageTypes());
    }

    public Settings getSettings() {
        return settings;
    }

    public FallDamageService getFallDamageService() {
        return fallDamageService;
    }
}
