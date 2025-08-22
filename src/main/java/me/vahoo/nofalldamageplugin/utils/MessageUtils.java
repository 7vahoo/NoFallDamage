package me.vahoo.nofalldamageplugin.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

public class MessageUtils {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacyAmpersand();

    public static void sendActionBar(Player player, String message) {
        if (player == null || message == null || message.isEmpty()) return;
        Component component = LEGACY.deserialize(message);
        player.sendActionBar(component);
    }

    public static void sendActionBar(Player player, String message, NamedTextColor color) {
        if (player == null || message == null || message.isEmpty()) return;
        player.sendActionBar(Component.text(message).color(color));
    }

    public static void sendDamageCancelled(Player player, String template, String damageType) {
        if (player == null) return;
        String pretty = damageType.substring(0, 1).toUpperCase() + damageType.substring(1).toLowerCase();
        String formatted = template.replace("{type}", pretty);
        sendActionBar(player, formatted);
    }
}