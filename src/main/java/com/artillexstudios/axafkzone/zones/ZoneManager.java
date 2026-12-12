package com.artillexstudios.axafkzone.zones;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ZoneManager {
    private static final Map<String, Zone> zones = new ConcurrentHashMap<>();
    private static final Map<Player, Zone> playerZones = new ConcurrentHashMap<>();

    @NotNull
    public static Map<String, Zone> getZones() {
        return zones;
    }

    public static Map<Player, Zone> getPlayerZones() {
        return playerZones;
    }

    public static void addZone(@NotNull Zone zone) {
        zones.put(zone.getName(), zone);
    }

    @Nullable
    public static Zone getZoneByName(@NotNull String name) {
        if (!zones.containsKey(name)) return null;
        return zones.get(name);
    }

    public static void setZoneOfPlayer(@NotNull Player player, @Nullable Zone zone) {
        if (zone == null) {
            playerZones.remove(player);
        } else {
            playerZones.put(player, zone);
        }
    }

    @Nullable
    public static Zone getZone(@NotNull Player player) {
        return playerZones.get(player);
    }

    public static void removeZone(@NotNull Zone zone) {
        zones.remove(zone.getName());
        zone.disable();
    }
}
