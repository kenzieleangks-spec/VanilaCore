package com.vanilacore;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RegisterCommand implements CommandExecutor {

    private final VanilaCore plugin;

    public RegisterCommand(VanilaCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can register.");
            return true;
        }

        if (plugin.getLoginManager().isRegistered(p)) {
            p.sendMessage("§cKamu sudah terdaftar! Gunakan /login <password>");
            return true;
        }

        if (args.length < 2) {
            p.sendMessage("§eUsage: /register <password> <password>");
            return true;
        }

        int minLen = plugin.getConfig().getInt("login.min_password_length", 6);
        if (args[0].length() < minLen) {
            p.sendMessage("§cPassword minimal " + minLen + " karakter!");
            return true;
        }

        if (!args[0].equals(args[1])) {
            p.sendMessage("§cPassword tidak sama!");
            return true;
        }

        plugin.getLoginManager().register(p, args[0]);
        p.sendMessage("§a[VanilaCore] §fBerhasil register! Kamu sudah login.");
        return true;
    }
}
