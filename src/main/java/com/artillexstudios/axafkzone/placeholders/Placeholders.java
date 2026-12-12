package com.artillexstudios.axafkzone.placeholders;

import com.artillexstudios.axafkzone.zones.Zone;
import com.artillexstudios.axafkzone.zones.ZoneManager;
import com.artillexstudios.axapi.placeholders.PlaceholderHandler;
import org.bukkit.entity.Player;

public class Placeholders {

    public static void load() {
        String empty = "";
        PlaceholderHandler.register("name", ctx -> {
            Player player = ctx.resolve(Player.class);
            if (player == null) return empty;
            Zone zone = ZoneManager.getZone(player);
            if (zone == null) return empty;
            return zone.getName();
        }, true);

        PlaceholderHandler.register("is_afk", ctx -> {
            Player player = ctx.resolve(Player.class);
            if (player == null) return empty;
            Zone zone = ZoneManager.getZone(player);
            return String.valueOf(zone != null);
        }, true);
    }
}
