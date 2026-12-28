package com.vanilacore;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class AutoAnnouncementTask extends BukkitRunnable {

    private final VanilaCore plugin;
    private int index = 0;

    public AutoAnnouncementTask(VanilaCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        if (!plugin.getConfig().getBoolean("announcement.enabled", true)) return;

        List<String> messages = plugin.getConfig().getStringList("announcement.messages");
        if (messages.isEmpty()) return;

        if (index >= messages.size()) index = 0;

        String msg = messages.get(index);
        Bukkit.broadcastMessage(msg);
        index++;
    }
}
