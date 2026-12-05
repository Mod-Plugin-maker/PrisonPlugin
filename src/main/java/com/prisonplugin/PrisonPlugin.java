package com.prisonplugin;

import org.bukkit.plugin.java.JavaPlugin;
import com.prisonplugin.commands.PrisonCommand;
import com.prisonplugin.commands.KeycardCommand;
import com.prisonplugin.commands.GearCommand;
import com.prisonplugin.listeners.KeycardListener;
import com.prisonplugin.listeners.TazerListener;
import com.prisonplugin.listeners.CuffListener;
import com.prisonplugin.listeners.GuardToolsListener;
import com.prisonplugin.items.ItemManager;
import com.prisonplugin.lockdown.LockdownManager;

public class PrisonPlugin extends JavaPlugin {

    private static PrisonPlugin instance;
    private ItemManager itemManager;
    private LockdownManager lockdownManager;

    @Override
    public void onEnable() {
        instance = this;
        itemManager = new ItemManager(this);
        lockdownManager = new LockdownManager(this);

        // Register commands
        getCommand("prison").setExecutor(new PrisonCommand(this));
        getCommand("keycard").setExecutor(new KeycardCommand(this));
        getCommand("gear").setExecutor(new GearCommand(this));

        // Register listeners
        getServer().getPluginManager().registerEvents(new KeycardListener(this), this);
        getServer().getPluginManager().registerEvents(new TazerListener(this), this);
        getServer().getPluginManager().registerEvents(new CuffListener(this), this);
        getServer().getPluginManager().registerEvents(new GuardToolsListener(this), this);

        getLogger().info("PrisonPlugin enabled! /prison build | /prison lockdown | /gear");
    }

    @Override
    public void onDisable() {
        getLogger().info("PrisonPlugin disabled.");
    }

    public static PrisonPlugin getInstance() {
        return instance;
    }

    public ItemManager getItemManager() {
        return itemManager;
    }

    public LockdownManager getLockdownManager() {
        return lockdownManager;
    }
}
