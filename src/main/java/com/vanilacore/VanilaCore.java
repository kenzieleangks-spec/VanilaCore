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

        getLogger().info("VanilaCore enabled! Fitur: Quest, Login, Broadcast, Anti-Cheat, Anti-Spam, Announcement, Guide");
    }

    public QuestManager getQuestManager() {
        return questManager;
    }

    public LoginManager getLoginManager() {
        return loginManager;
    }
}
