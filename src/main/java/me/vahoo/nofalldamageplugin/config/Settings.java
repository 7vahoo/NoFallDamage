package me.vahoo.nofalldamageplugin.config;

import java.util.Collections;
import java.util.Set;

public class Settings {
    private final boolean enabledGlobally;
    private final Set<String> disabledWorlds;

    public Settings(boolean enabledGlobally, Set<String> disabledWorlds) {
        this.enabledGlobally = enabledGlobally;
        this.disabledWorlds = Collections.unmodifiableSet(disabledWorlds);
    }

    public boolean isEnabledGlobally() {
        return enabledGlobally;
    }

    public Set<String> getDisabledWorlds() {
        return disabledWorlds;
    }
}
