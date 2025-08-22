package me.vahoo.nofalldamageplugin.config;

import me.vahoo.nofalldamageplugin.service.DamageType;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class Settings {
    private final boolean enabledGlobally;
    private final Set<String> disabledWorlds;
    private final Set<DamageType> disabledDamageTypes;
    private final Map<String, String> messages;

    public Settings(boolean enabledGlobally, Set<String> disabledWorlds,
                    Set<DamageType> disabledDamageTypes, Map<String, String> messages) {
        this.enabledGlobally = enabledGlobally;
        this.disabledWorlds = Collections.unmodifiableSet(disabledWorlds);
        this.disabledDamageTypes = Collections.unmodifiableSet(disabledDamageTypes);
        this.messages = Collections.unmodifiableMap(messages);
    }

    public boolean isEnabledGlobally() {

        return enabledGlobally;
    }

    public Set<DamageType> getDisabledDamageTypes() {

        return disabledDamageTypes;
    }

    public Map<String, String> getMessages() {

        return messages;
    }

    public boolean isWorldDisabled(String world) {
        return disabledWorlds.contains(world);
    }
}
