package com.darksoldier1404.dpis.commands;

import com.darksoldier1404.dpis.functions.DPISFunction;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static com.darksoldier1404.dpis.ItemSkin.plugin;

public class DPISCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!sender.isOp()) {
            sender.sendMessage("§cYou do not have permission to use this command.");
            return true;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used in-game.");
            return true;
        }
        Player p = (Player) sender;
        if (args.length == 0) {
            sender.sendMessage(plugin.getPrefix() + "/dpis create <name> - 카테고리 생성");
            sender.sendMessage(plugin.getPrefix() + "/dpis edit <name> - 카테고리 수정");
            sender.sendMessage(plugin.getPrefix() + "/dpis maxPage <name> <maxpage> - 카테고리 최대 페이지 설정");
            sender.sendMessage(plugin.getPrefix() + "/dpis open <name> - 카테고리 오픈");
            sender.sendMessage(plugin.getPrefix() + "/dpis rsset - 스킨제거 아이템 설정");
            sender.sendMessage(plugin.getPrefix() + "/dpis rsget - 스킨제거 아이템 지급");
            return true;
        }
        if (args[0].equalsIgnoreCase("create")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getPrefix() + "/dpis create <name> - 카테고리 생성");
                return false;
            }
            DPISFunction.createCategory(p, args[1]);
            return true;
        }
        if (args[0].equalsIgnoreCase("edit")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getPrefix() + "/dpis edit <name> - 카테고리 수정");
                return false;
            }
            DPISFunction.editCategory(p, args[1]);
            return true;
        }
        if (args[0].equalsIgnoreCase("delete")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getPrefix() + "/dpis delete <name> - 카테고리 삭제");
                return false;
            }
            DPISFunction.deleteCategory(p, args[1]);
            return true;
        }
        if (args[0].equalsIgnoreCase("maxpage")) {
            if (args.length < 3) {
                sender.sendMessage(plugin.getPrefix() + "/dpis maxpage <name> <maxpage> - 카테고리 최대 페이지 설정");
                return false;
            }
            try {
                int maxPage = Integer.parseInt(args[2]);
                DPISFunction.setCategoryMaxPage(p, args[1], maxPage);
            } catch (NumberFormatException e) {
                sender.sendMessage(plugin.getPrefix() + "§cInvalid number format for max page.");
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("open")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getPrefix() + "/dpis open <name> - 카테고리 오픈");
                return false;
            }
            DPISFunction.openCategory(p, args[1]);
            return true;
        }
        if (args[0].equalsIgnoreCase("rsset")) {
            DPISFunction.setRemoveSkinItem(p);
            return true;
        }
        if (args[0].equalsIgnoreCase("rsget")) {
            p.getInventory().addItem(DPISFunction.getRemoveSkinItem());
            return true;
        }
        // reload
        if( args[0].equalsIgnoreCase("reload")) {
            plugin.reload();
            sender.sendMessage(plugin.getPrefix() + "§aConfiguration reloaded successfully.");
            return true;
        }
        return false;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            return Arrays.asList("create", "edit", "delete", "maxpage", "open", "rsset", "rsget", "reload");
        }
        if (args.length == 2) {
            return DPISFunction.getCategoryList();
        }
        return Collections.emptyList();
    }
}
