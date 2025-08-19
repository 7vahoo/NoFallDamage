package me.vahoo.nofalldamageplugin;

import me.vahoo.nofalldamageplugin.commands.ReloadCommand;
import me.vahoo.nofalldamageplugin.listeners.FallDamageListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class NoFallDamagePlugin extends JavaPlugin {

    private boolean enabled;
    private List<String> disabledWorlds;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfig();

        getCommand("nofalldamage").setExecutor(new ReloadCommand(this));
        getServer().getPluginManager().registerEvents(new FallDamageListener(this), this);

        getLogger().info("Plugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NoFallDamage disabled!");
    }

    public void loadConfig() {
        reloadConfig();
        enabled = getConfig().getBoolean("enabled", true);
        disabledWorlds = getConfig().getStringList("disabled-worlds");
    }

    public boolean isEnabledGlobally() {
        return enabled;
    }

    public List<String> getDisabledWorlds() {
        return disabledWorlds;
    }
}
