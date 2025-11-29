package com.darksoldier1404.dpis.functions;

import com.darksoldier1404.dppc.api.inventory.DInventory;
import com.darksoldier1404.dppc.utils.ConfigUtils;
import com.darksoldier1404.dppc.utils.NBT;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static com.darksoldier1404.dpis.ItemSkin.*;

public class DPISFunction {

    public static void init() {
        for (YamlConfiguration data : ConfigUtils.loadCustomDataList(plugin, "ItemSkins")) {
            String category = data.getString("Name");
            DInventory inv = new DInventory("ItemSkin : " + category, 54, true, true, plugin).deserialize(data);
            itemSkins.put(category, inv);
        }
    }

    public static void saveData() {
        itemSkins.keySet().forEach(name -> {
            DInventory inv = itemSkins.get(name);
            YamlConfiguration data = new YamlConfiguration();
            data.set("Name", name);
            ConfigUtils.saveCustomData(plugin, inv.serialize(data), name, "ItemSkins");
        });
    }

    public static void createCategory(Player p, String name) {
        if (!isExistCategory(name)) {
            DInventory inv = new DInventory("ItemSkin : " + name, 54, true, true, plugin);
            inv.applyDefaultPageTools();
            inv.update();
            itemSkins.put(name, inv);
            saveData();
            p.sendMessage(plugin.getPrefix() + "§aCategory created successfully!");
        } else {
            p.sendMessage(plugin.getPrefix() + "§cCategory already exists!");
        }
    }

    public static void deleteCategory(Player p, String name) {
        if (isExistCategory(name)) {
            itemSkins.remove(name);
            new File(plugin.getDataFolder(), "ItemSkins/" + name + ".yml").delete();
            p.sendMessage(plugin.getPrefix() + "§aCategory deleted successfully!");
        } else {
            p.sendMessage(plugin.getPrefix() + "§cCategory not found!");
        }
    }

    public static void editCategory(Player p, String name) {
        if (isExistCategory(name)) {
            DInventory inv = itemSkins.get(name);
            inv.setObj(name);
            inv.setChannel(1);
            inv.openInventory(p);
        } else {
            p.sendMessage(plugin.getPrefix() + "§cCategory not found!");
        }
    }

    public static void saveCategory(Player p, DInventory inv) {
        inv.applyChanges();
        inv.update();
        itemSkins.put((String) inv.getObj(), inv);
        saveData();
        p.sendMessage(plugin.getPrefix() + "§aCategory saved successfully!");
    }

    public static void openCategory(Player p, String name) {
        if (isExistCategory(name)) {
            DInventory inv = itemSkins.get(name).clone();
            inv.setChannel(0);
            inv.openInventory(p);
        } else {
            p.sendMessage(plugin.getPrefix() + "§cCategory not found!");
        }
    }

    public static ItemStack applySkinInfo(ItemStack item, String category) {
        // add lore
        if (item == null) return null;
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§b스킨 아이템 - §f[§e" + category + "§f]");
        List<String> lore = new ArrayList<>();
        lore.add("§a해당 아이템을 드래그 드롭하면 스킨이 적용됩니다");
        meta.setLore(lore);
        item.setItemMeta(meta);
        return NBT.setStringTag(item, "dpis_skin", category);
    }

    public static boolean isExistCategory(String name) {
        return itemSkins.containsKey(name);
    }

    public static List<String> getCategoryList() {
        return new ArrayList<>(itemSkins.keySet());
    }

    public static void setCategoryMaxPage(Player p, @NotNull String arg, int maxPage) {
        if (!isExistCategory(arg)) {
            p.sendMessage(plugin.getPrefix() + "§cCategory not found!");
            return;
        }
        if (maxPage < 1) {
            p.sendMessage(plugin.getPrefix() + "§cMax page must be greater than 0!");
            return;
        }
        DInventory inv = itemSkins.get(arg);
        inv.setPages(maxPage);
        itemSkins.put(arg, inv);
        saveData();
        p.sendMessage(plugin.getPrefix() + "§aMax page set to " + maxPage + " for category " + arg + ".");
    }

    public static void setRemoveSkinItem(Player p) {
        DInventory inv = new DInventory("Remove Skin Item", 27, plugin);
        ItemStack pane = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta paneMeta = pane.getItemMeta();
        paneMeta.setDisplayName(" ");
        paneMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        pane.setItemMeta(paneMeta);
        for (int i = 0; i < 27; i++) {
            inv.setItem(i, pane);
        }
        inv.setItem(13, null);
        if (plugin.getConfig().get("Settings.RemoveSkinItem") != null) {
            ItemStack item = new ItemStack(plugin.getConfig().getItemStack("Settings.RemoveSkinItem"));
            inv.setItem(13, item);
        }
        inv.setChannel(10);
        inv.openInventory(p);
    }

    public static ItemStack getRemoveSkinItem() {
        ItemStack item = plugin.getConfig().getItemStack("Settings.RemoveSkinItem");
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§c스킨 제거 아이템");
        List<String> lore = new ArrayList<>();
        lore.add("§7이 아이템을 사용하여 스킨을 제거할 수 있습니다.");
        meta.setLore(lore);
        item.setItemMeta(meta);
        return NBT.setStringTag(item, "dpis_remove_skin", "true");
    }

    public static void saveRemoveSkinItem(Player p, ItemStack item) {
        plugin.getConfig().set("Settings.RemoveSkinItem", item);
        plugin.saveDataContainer();
        p.sendMessage(plugin.getPrefix() + "§aRemove skin item saved successfully!");
    }
}
