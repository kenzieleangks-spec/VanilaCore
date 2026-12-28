package com.vanilacore;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class BroadcastCommand implements CommandExecutor {

    private final VanilaCore plugin;

    public BroadcastCommand(VanilaCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length < 1) {
            sender.sendMessage("§eUsage: /bc <pesan>");
            return true;
        }

        String message = String.join(" ", args);
        String formatted = "§6§l[Broadcast] §f" + message;

        Bukkit.broadcastMessage(formatted);
        return true;
    }
}
