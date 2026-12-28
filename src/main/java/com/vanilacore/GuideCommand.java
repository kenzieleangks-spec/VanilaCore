package com.vanilacore;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuideCommand implements CommandExecutor {

    private final VanilaCore plugin;

    public GuideCommand(VanilaCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open this GUI.");
            return true;
        }

        Inventory gui = Bukkit.createInventory(null, 27, "§8VanilaCore §7- §fGuide");

        ItemStack border = borderPane();
        for (int i = 0; i < 27; i++) gui.setItem(i, border);

        gui.setItem(10, item(Material.BOOK, "§6Welcome to Vanila SMP",
                "§7Server Vanila murni tanpa economy.",
                "§7Nikmati proses survival-mu!"));

        gui.setItem(11, item(Material.IRON_SWORD, "§cCommands",
                "§7/quest §f- Misi harian",
                "§7/stats §f- Statistik kamu",
                "§7/top §f- Leaderboard",
                "§7/ranks §f- Daftar rank"));

        gui.setItem(12, item(Material.RED_BED, "§aHome System",
                "§7/sethome <nama> §f- Simpan home",
                "§7/home §f- Buka GUI home",
                "§7/delhome <nama> §f- Hapus home",
                "§7/listhome §f- Daftar home"));

        gui.setItem(13, item(Material.IRON_DOOR, "§eAccount Security",
                "§7/register <pass> <pass>",
                "§7/login <pass>",
                "§7Wajib login sebelum main!"));

        gui.setItem(14, item(Material.BELL, "§bBroadcast & Info",
                "§7/bc <pesan> §f- Broadcast (OP)",
                "§7/guide §f- Buka panduan ini"));

        gui.setItem(15, item(Material.TORCH, "§6Tips & Motivasi",
                "§7Klaim quest tiap hari buat reward.",
                "§7Jangan menyerah bangun base!",
                "§7Vanila murni, nikmati prosesnya!"));

        gui.setItem(16, item(Material.BARRIER, "§cRules",
                "§7- No cheat / xray",
                "§7- No griefing",
                "§7- No spam chat"));

        p.openInventory(gui);
        return true;
    }

    private ItemStack borderPane() {
        ItemStack it = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta meta = it.getItemMeta();
        meta.setDisplayName(" ");
        it.setItemMeta(meta);
        return it;
    }

    private ItemStack item(Material mat, String name, String... lore) {
        ItemStack it = new ItemStack(mat);
        ItemMeta meta = it.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        it.setItemMeta(meta);
        return it;
    }
}
