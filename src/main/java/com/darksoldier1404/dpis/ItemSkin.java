package com.darksoldier1404.dpis;

import com.darksoldier1404.dpis.commands.DPISCommand;
import com.darksoldier1404.dpis.events.DPISEvent;
import com.darksoldier1404.dpis.functions.DPISFunction;
import com.darksoldier1404.dppc.annotation.DPPCoreVersion;
import com.darksoldier1404.dppc.api.inventory.DInventory;
import com.darksoldier1404.dppc.data.DPlugin;
import com.darksoldier1404.dppc.utils.PluginUtil;

import java.util.HashMap;
import java.util.Map;

@DPPCoreVersion(since = "5.3.0")
public class ItemSkin extends DPlugin {
    public static ItemSkin plugin;
    public static Map<String, DInventory> itemSkins = new HashMap<>();

    public static ItemSkin getInstance() {
        return plugin;
    }

    public ItemSkin() {
        super(false);
        plugin = this;
        init();
    }

    @Override
    public void onLoad() {
        PluginUtil.addPlugin(plugin, 27273);
    }

    @Override
    public void onEnable() {
        DPISFunction.init();
        plugin.getServer().getPluginManager().registerEvents(new DPISEvent(), plugin);
        getCommand("dpis").setExecutor(new DPISCommand());
    }

    @Override
    public void onDisable() {
        saveAllData();
        DPISFunction.saveData();
    }
}
