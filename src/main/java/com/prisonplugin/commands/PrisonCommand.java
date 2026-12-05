package com.prisonplugin.commands;

import com.prisonplugin.PrisonPlugin;
import com.prisonplugin.prison.PrisonBuilder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PrisonCommand implements CommandExecutor {

    private final PrisonPlugin plugin;

    public PrisonCommand(PrisonPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0) {
            sendHelp(player);
            return true;
        }

        String sub = args[0].toLowerCase();

        switch (sub) {
            case "build" -> {
                if (!player.hasPermission("prison.admin")) {
                    player.sendMessage(Component.text("No permission.", NamedTextColor.RED));
                    return true;
                }
                player.sendMessage(Component.text("Building prison... This may take a moment.", NamedTextColor.GREEN));
                new PrisonBuilder(plugin).buildPrison(player.getLocation());
                player.sendMessage(Component.text("Prison built successfully! Use a keycard on the 3x3 doors.", NamedTextColor.GREEN));
            }
            case "lockdown" -> {
                if (!player.hasPermission("prison.lockdown")) {
                    player.sendMessage(Component.text("No permission.", NamedTextColor.RED));
                    return true;
                }
                if (args.length < 2) {
                    plugin.getLockdownManager().status(player);
                    player.sendMessage(Component.text("Usage: /prison lockdown <on|off|status>", NamedTextColor.YELLOW));
                    return true;
                }
                switch (args[1].toLowerCase()) {
                    case "on", "start", "enable" -> plugin.getLockdownManager().startLockdown(player);
                    case "off", "end", "stop", "disable" -> plugin.getLockdownManager().endLockdown(player);
                    case "status" -> plugin.getLockdownManager().status(player);
                    default -> player.sendMessage(Component.text("Usage: /prison lockdown <on|off|status>", NamedTextColor.YELLOW));
                }
            }
            case "help" -> sendHelp(player);
            default -> player.sendMessage(Component.text("Unknown subcommand. Use /prison help", NamedTextColor.RED));
        }
        return true;
    }

    private void sendHelp(Player player) {
        player.sendMessage(Component.text("===== Prison Commands =====", NamedTextColor.GOLD));
        player.sendMessage(Component.text("/prison build", NamedTextColor.YELLOW)
                .append(Component.text(" - Build the prison structure", NamedTextColor.GRAY)));
        player.sendMessage(Component.text("/prison lockdown on|off|status", NamedTextColor.YELLOW)
                .append(Component.text(" - Control prison lockdown", NamedTextColor.GRAY)));
        player.sendMessage(Component.text("/keycard", NamedTextColor.YELLOW)
                .append(Component.text(" - Get a keycard", NamedTextColor.GRAY)));
        player.sendMessage(Component.text("/gear", NamedTextColor.YELLOW)
                .append(Component.text(" - Get full guard loadout", NamedTextColor.GRAY)));
    }
}
