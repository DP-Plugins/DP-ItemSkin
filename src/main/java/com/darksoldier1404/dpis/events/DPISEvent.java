package com.darksoldier1404.dpis.events;

import com.darksoldier1404.dpis.ItemSkin;
import com.darksoldier1404.dpis.functions.DPISFunction;
import com.darksoldier1404.dppc.api.inventory.DInventory;
import com.darksoldier1404.dppc.events.dinventory.DInventoryClickEvent;
import com.darksoldier1404.dppc.events.dinventory.DInventoryCloseEvent;
import com.darksoldier1404.dppc.utils.NBT;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import static com.darksoldier1404.dpis.ItemSkin.plugin;

public class DPISEvent implements Listener {

    @EventHandler
    public void onInventoryClose(DInventoryCloseEvent e) {
        DInventory inv = e.getDInventory();
        if (inv.isValidHandler(ItemSkin.getInstance())) {
            if (inv.isValidChannel(1)) {
                DPISFunction.saveCategory((Player) e.getPlayer(), inv);
            }
            if (inv.isValidChannel(10)) {
                DPISFunction.saveRemoveSkinItem((Player) e.getPlayer(), inv.getItem(13));
            }
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        if (e.getClickedInventory() == null || e.getClickedInventory().getHolder() == null)
            return;
        if (e.getClickedInventory().getHolder() instanceof DInventory) {
            DInventory inv = (DInventory)e.getClickedInventory().getHolder();
            if (inv.isValidHandler(ItemSkin.getInstance())) {
                ItemStack item = e.getCurrentItem();
                if (item != null && item.getType().isAir())
                    return;
                if (NBT.hasTagKey(item, "dppc_prevpage")) {
                    inv.applyChanges();
                    inv.prevPage();
                    e.setCancelled(true);
                    return;
                }
                if (NBT.hasTagKey(item, "dppc_nextpage")) {
                    inv.applyChanges();
                    inv.nextPage();
                    e.setCancelled(true);
                    return;
                }
                if (NBT.hasTagKey(item, "dppc_clickcancel")) {
                    e.setCancelled(true);
                    return;
                }
                if (inv.isValidChannel(0)) {
                    e.setCancelled(true);
                    if (e.getCurrentItem() != null) {
                        item = e.getCurrentItem().clone();
                        item = DPISFunction.applySkinInfo(item, (String)inv.getObj());
                        if (e.getClick() == ClickType.LEFT || e.getClick() == ClickType.RIGHT)
                            e.setCursor(item);
                        if (e.getClick() == ClickType.CREATIVE || e.getClick() == ClickType.MIDDLE) {
                            item.setAmount(item.getMaxStackSize());
                            e.setCursor(item);
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onDamageSkinItemEntity(EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player) {
            Player p = (Player) e.getDamager();
            ItemStack itemInMainHand = p.getInventory().getItemInMainHand();
            ItemStack itemInOffHand = p.getInventory().getItemInOffHand();
            if (NBT.hasTagKey(itemInMainHand, "dpis_skin")) {
                e.setCancelled(true);
                return;
            }
            if (NBT.hasTagKey(itemInOffHand, "dpis_skin")) {
                e.setCancelled(true);
                return;
            }
        }
    }

    @EventHandler
    public void onInteractSkinItemEntity(PlayerInteractEntityEvent e) {
        ItemStack itemInMainHand = e.getPlayer().getInventory().getItemInMainHand();
        ItemStack itemInOffHand = e.getPlayer().getInventory().getItemInOffHand();
        if (NBT.hasTagKey(itemInMainHand, "dpis_skin")) {
            e.setCancelled(true);
            return;
        }
        if (NBT.hasTagKey(itemInOffHand, "dpis_skin")) {
            e.setCancelled(true);
            return;
        }
    }

    @EventHandler
    public void onInteractSkinItem(PlayerInteractEvent e) {
        ItemStack itemInMainHand = e.getPlayer().getInventory().getItemInMainHand();
        ItemStack itemInOffHand = e.getPlayer().getInventory().getItemInOffHand();
        if (NBT.hasTagKey(itemInMainHand, "dpis_skin")) {
            e.setCancelled(true);
            return;
        }
        if (NBT.hasTagKey(itemInOffHand, "dpis_skin")) {
            e.setCancelled(true);
            return;
        }
    }

    @EventHandler
    public void onInventoryClickWithSkinItem(InventoryClickEvent e) {
        if (e.getClickedInventory() == null) {
            return;
        }
        if (e.getInventory().getHolder() != null) {
            if (e.getInventory().getHolder() instanceof DInventory) {
                return;
            }
        }
        ItemStack cursor = e.getCursor();
        ItemStack item = e.getCurrentItem();
        if (cursor == null || cursor.getType().isAir()) {
            return;
        }
        if (item == null || item.getType().isAir()) {
            return;
        }
        if (NBT.hasTagKey(cursor, "dpis_skin")) {
            e.setCancelled(true);
            if (item.getType() != cursor.getType()) {
                e.getWhoClicked().sendMessage(plugin.getPrefix() + "§c스킨을 적용할 아이템과 스킨 아이템의 종류가 같아야 합니다.");
                return;
            }
            ItemMeta im = item.getItemMeta();
            if (im.hasCustomModelData()) {
                e.getWhoClicked().sendMessage(plugin.getPrefix() + "§c이미 스킨이 설정된 아이템에는 적용할 수 없습니다.");
                return;
            }
            if (item != null && !item.getType().isAir()) {
                ItemMeta cm = cursor.getItemMeta();
                im.setCustomModelData(cm.getCustomModelData());
                item.setItemMeta(im);
                e.setCurrentItem(NBT.setItemStackTag(item, "dpis_skin_applied", cursor));
                e.setCursor(null);
                e.getWhoClicked().sendMessage(plugin.getPrefix() + "§a아이템에 스킨이 적용되었습니다.");
            }
        }
        if (NBT.hasTagKey(cursor, "dpis_remove_skin")) {
            e.setCancelled(true);
            ItemMeta im = item.getItemMeta();
            if (!im.hasCustomModelData()) {
                e.getWhoClicked().sendMessage(plugin.getPrefix() + "§c스킨이 설정되지 않은 아이템에는 적용할 수 없습니다.");
                return;
            }
            if (item != null && !item.getType().isAir()) {
                im.setCustomModelData(null);
                item.setItemMeta(im);
                e.setCursor(NBT.getItemStackTag(item, "dpis_skin_applied"));
                e.setCurrentItem(NBT.removeTag(item, "dpis_skin_applied"));
                e.getWhoClicked().sendMessage(plugin.getPrefix() + "§a아이템의 스킨이 제거되었습니다.");
            }
        }
    }
}