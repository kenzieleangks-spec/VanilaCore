package com.vanilacore;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AntiSpamListener implements Listener {

    private final VanilaCore plugin;
    private final Map<UUID, Long> lastChat = new HashMap<>();

    public AntiSpamListener(VanilaCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent e) {
        Player p = e.getPlayer();

        if (p.isOp() || p.hasPermission("vanilacore.admin")) return;

        long cooldownMs = plugin.getConfig().getInt("chat.cooldown_seconds", 2) * 1000L;
        long now = System.currentTimeMillis();
        long last = lastChat.getOrDefault(p.getUniqueId(), 0L);

        if (now - last < cooldownMs) {
            e.setCancelled(true);
            long remain = (cooldownMs - (now - last)) / 1000L;
            p.sendMessage("§c[VanilaCore] §fJangan spam chat! Tunggu §e" + (remain + 1) + "§f detik.");
            return;
        }

        lastChat.put(p.getUniqueId(), now);
    }
}
