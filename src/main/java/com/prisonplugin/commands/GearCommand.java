package com.prisonplugin.commands;

import com.prisonplugin.PrisonPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class GearCommand implements CommandExecutor {

    private final PrisonPlugin plugin;

    public GearCommand(PrisonPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("prison.gear")) {
            player.sendMessage(Component.text("You do not have permission to use this command.", NamedTextColor.RED));
            return true;
        }

        // Full guard loadout
        ItemStack[] gear = {
                plugin.getItemManager().createTazer(),
                plugin.getItemManager().createBaton(),
                plugin.getItemManager().createCuffs(),
                plugin.getItemManager().createCuffKey(),
                plugin.getItemManager().createPepperSpray(),
                plugin.getItemManager().createPepperSpray(),
                plugin.getItemManager().createRiotShield(),
                plugin.getItemManager().createRadio(),
                plugin.getItemManager().createGuardBadge(),
                plugin.getItemManager().createKeycard(),
                plugin.getItemManager().createGuardHelmet(),
                plugin.getItemManager().createGuardChestplate(),
                plugin.getItemManager().createGuardLeggings(),
                plugin.getItemManager().createGuardBoots()
        };

        player.getInventory().addItem(gear);

        player.sendMessage(Component.text("══════════════════════════════════", NamedTextColor.DARK_AQUA));
        player.sendMessage(Component.text("  GUARD LOADOUT EQUIPPED", NamedTextColor.AQUA));
        player.sendMessage(Component.text("══════════════════════════════════", NamedTextColor.DARK_AQUA));
        player.sendMessage(Component.text("• Tazer & Police Baton", NamedTextColor.GRAY));
        player.sendMessage(Component.text("• Handcuffs + Key", NamedTextColor.GRAY));
        player.sendMessage(Component.text("• Pepper Spray (x2)", NamedTextColor.GRAY));
        player.sendMessage(Component.text("• Riot Shield & Radio", NamedTextColor.GRAY));
        player.sendMessage(Component.text("• Guard Badge & Keycard", NamedTextColor.GRAY));
        player.sendMessage(Component.text("• Full dark blue leather armor set", NamedTextColor.GRAY));
        player.sendMessage(Component.text("══════════════════════════════════", NamedTextColor.DARK_AQUA));

        return true;
    }
}
