package com.vanilacore;

import org.bukkit.plugin.java.JavaPlugin;

public class VanilaCore extends JavaPlugin {

    private QuestManager questManager;
    private LoginManager loginManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        questManager = new QuestManager(this);
        loginManager = new LoginManager(this);

        // Commands
        if (getCommand("quest") != null) getCommand("quest").setExecutor(new QuestCommand(this));
        if (getCommand("register") != null) getCommand("register").setExecutor(new RegisterCommand(this));
        if (getCommand("login") != null) getCommand("login").setExecutor(new LoginCommand(this));
        if (getCommand("bc") != null) getCommand("bc").setExecutor(new BroadcastCommand(this));
        if (getCommand("guide") != null) getCommand("guide").setExecutor(new GuideCommand(this));

        // Listeners
        getServer().getPluginManager().registerEvents(new LoginListener(this), this);
        getServer().getPluginManager().registerEvents(new QuestListener(this), this);
        getServer().getPluginManager().registerEvents(new QuestGuiListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiSpamListener(this), this);
        getServer().getPluginManager().registerEvents(new GuiProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiCheatListener(this), this);

        // Auto Announcement tiap 5 menit
        int intervalMinutes = getConfig().getInt("announcement.interval_minutes", 5);
        long ticks = intervalMinutes * 60L * 20L;
        new AutoAnnouncementTask(this).runTaskTimer(this, ticks, ticks);

        getLogger().info("VanilaCore enabled! Fitur: Quest, Login, Broadcast, Anti-Cheat, Anti-Spam, Announcement, Guide");
    }

    public QuestManager getQuestManager() {
        return questManager;
    }

    public LoginManager getLoginManager() {
        return loginManager;
    }
}
