package com.vanilacore;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.Map;

public class QuestListener implements Listener {

    private final VanilaCore plugin;

    public QuestListener(VanilaCore plugin) {
        this.plugin = plugin;
    }

    private void add(Player p, String type, int amount) {
        for (Map<?, ?> q : plugin.getQuestManager().getQuests()) {
            if (String.valueOf(q.get("type")).equalsIgnoreCase(type)) {
                String id = String.valueOf(q.get("id"));
                if (!plugin.getQuestManager().isClaimed(p, id)) {
                    plugin.getQuestManager().addProgress(p, id, amount);
                }
            }
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        Material type = e.getBlock().getType();
        if (type.name().endsWith("_LOG")) add(p, "BREAK_LOG", 1);
        else if (type.name().contains("STONE") || type.name().contains("COBBLE")
                || type.name().contains("ORE") || type.name().contains("DIRT")) {
            add(p, "BREAK_BLOCK", 1);
        }
        if (type == Material.WHEAT || type == Material.CARROTS || type == Material.POTATOES) {
            add(p, "HARVEST", 1);
        }
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        add(e.getPlayer(), "PLACE_BLOCK", 1);
    }

    @EventHandler
    public void onCraft(CraftItemEvent e) {
        if (e.getWhoClicked() instanceof Player p) add(p, "CRAFT_ITEM", 1);
    }

    @EventHandler
    public void onKill(EntityDeathEvent e) {
        Player killer = e.getEntity().getKiller();
        if (killer != null) add(killer, "KILL_MOB", 1);
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (e.getFrom().distance(e.getTo()) > 0.05) {
            add(p, "WALK", 1);
        }
    }
}
