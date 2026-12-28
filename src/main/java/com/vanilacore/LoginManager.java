package com.vanilacore;

import org.bukkit.entity.Player;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class LoginManager {

    private final VanilaCore plugin;
    private final Set<UUID> loggedIn = new HashSet<>();

    public LoginManager(VanilaCore plugin) {
        this.plugin = plugin;
    }

    public boolean isRegistered(Player p) {
        return plugin.getConfig().contains("passwords." + p.getUniqueId());
    }

    public boolean isLoggedIn(Player p) {
        return loggedIn.contains(p.getUniqueId());
    }

    public void setLoggedIn(Player p, boolean status) {
        if (status) loggedIn.add(p.getUniqueId());
        else loggedIn.remove(p.getUniqueId());
    }

    public void register(Player p, String password) {
        plugin.getConfig().set("passwords." + p.getUniqueId(), hash(password));
        plugin.saveConfig();
        loggedIn.add(p.getUniqueId());
    }

    public boolean login(Player p, String password) {
        String saved = plugin.getConfig().getString("passwords." + p.getUniqueId());
        if (saved != null && saved.equals(hash(password))) {
            loggedIn.add(p.getUniqueId());
            return true;
        }
        return false;
    }

    private String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return password;
        }
    }
}
