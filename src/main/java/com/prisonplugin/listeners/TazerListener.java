package com.prisonplugin.listeners;

import com.prisonplugin.PrisonPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class TazerListener implements Listener {

    private final PrisonPlugin plugin;

    public TazerListener(PrisonPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (!(event.getEntity() instanceof Player victim)) return;

        ItemStack item = attacker.getInventory().getItemInMainHand();
        if (!plugin.getItemManager().isTazer(item)) return;

        // Cancel normal damage or reduce it heavily
        event.setDamage(0.5); // Tiny damage so it's not lethal

        // Apply Slowness 255 for 15 seconds (300 ticks)
        victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 15 * 20, 255, false, true, true));

        attacker.sendMessage(Component.text("You tazed " + victim.getName() + "!", NamedTextColor.YELLOW));
        victim.sendMessage(Component.text("You have been tazed! Movement severely restricted.", NamedTextColor.RED));

        attacker.playSound(attacker.getLocation(), Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0.5f, 2f);
        victim.playSound(victim.getLocation(), Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0.5f, 2f);
    }
}
