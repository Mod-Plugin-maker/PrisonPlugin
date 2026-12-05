package com.prisonplugin.listeners;

import com.prisonplugin.PrisonPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class CuffListener implements Listener {

    private final PrisonPlugin plugin;
    private final Set<UUID> cuffedPlayers = new HashSet<>();

    public CuffListener(PrisonPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        if (!(event.getRightClicked() instanceof Player target)) return;

        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (plugin.getItemManager().isCuffs(item)) {
            event.setCancelled(true);
            if (cuffedPlayers.contains(target.getUniqueId())) {
                player.sendMessage(Component.text(target.getName() + " is already cuffed.", NamedTextColor.RED));
                return;
            }

            cuffedPlayers.add(target.getUniqueId());
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, Integer.MAX_VALUE, 10, false, false, true));
            target.addPotionEffect(new PotionEffect(PotionEffectType.MINING_FATIGUE, Integer.MAX_VALUE, 10, false, false, true));
            target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, Integer.MAX_VALUE, 5, false, false, true));

            player.sendMessage(Component.text("You cuffed " + target.getName() + "!", NamedTextColor.GRAY));
            target.sendMessage(Component.text("You have been handcuffed!", NamedTextColor.RED));
            player.playSound(player.getLocation(), Sound.BLOCK_CHAIN_PLACE, 1f, 1f);
            target.playSound(target.getLocation(), Sound.BLOCK_CHAIN_PLACE, 1f, 1f);
            return;
        }

        if (plugin.getItemManager().isCuffKey(item)) {
            event.setCancelled(true);
            if (!cuffedPlayers.contains(target.getUniqueId())) {
                player.sendMessage(Component.text(target.getName() + " is not cuffed.", NamedTextColor.RED));
                return;
            }

            cuffedPlayers.remove(target.getUniqueId());
            target.removePotionEffect(PotionEffectType.SLOWNESS);
            target.removePotionEffect(PotionEffectType.MINING_FATIGUE);
            target.removePotionEffect(PotionEffectType.WEAKNESS);

            player.sendMessage(Component.text("You unlocked the cuffs on " + target.getName() + "!", NamedTextColor.AQUA));
            target.sendMessage(Component.text("Your handcuffs have been removed.", NamedTextColor.GREEN));
            player.playSound(player.getLocation(), Sound.BLOCK_CHAIN_BREAK, 1f, 1f);
            target.playSound(target.getLocation(), Sound.BLOCK_CHAIN_BREAK, 1f, 1f);
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (!cuffedPlayers.contains(player.getUniqueId())) return;

        if (event.getFrom().getX() != event.getTo().getX() || event.getFrom().getZ() != event.getTo().getZ()) {
            double dist = event.getFrom().distanceSquared(event.getTo());
            if (dist > 0.01) {
                event.setTo(event.getFrom());
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        cuffedPlayers.remove(event.getPlayer().getUniqueId());
    }

    public boolean isCuffed(Player player) {
        return cuffedPlayers.contains(player.getUniqueId());
    }
}
