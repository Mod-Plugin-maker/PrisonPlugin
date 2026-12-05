package com.prisonplugin.lockdown;

import com.prisonplugin.PrisonPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;

public class LockdownManager {

    private final PrisonPlugin plugin;
    private boolean lockdownActive = false;
    private BukkitTask alarmTask;

    public LockdownManager(PrisonPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean isLockdownActive() {
        return lockdownActive;
    }

    public void startLockdown(Player initiator) {
        if (lockdownActive) {
            initiator.sendMessage(Component.text("⚠ PRISON LOCKDOWN INITIATED ⚠", NamedTextColor.DARK_RED)
                    .append(Component.newline())
                    .append(Component.text("All keycard doors are now sealed. Remain in your cells.", NamedTextColor.RED)));

            // Fixed in full version - see local
            return;
        }

        lockdownActive = true;

        Component message = Component.text("⚠ PRISON LOCKDOWN INITIATED ⚠", NamedTextColor.DARK_RED)
                .append(Component.newline())
                .append(Component.text("All keycard doors are now sealed. Remain in your cells.", NamedTextColor.RED));

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(message);
            p.showTitle(Title.title(
                    Component.text("LOCKDOWN", NamedTextColor.DARK_RED),
                    Component.text("Doors sealed • Stay in your cell", NamedTextColor.RED),
                    Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(4), Duration.ofMillis(1000))
            ));
            p.playSound(p.getLocation(), Sound.EVENT_RAID_HORN, 1.5f, 0.8f);
        }

        alarmTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            if (!lockdownActive) return;
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.8f, 0.5f);
            }
        }, 40L, 160L);

        initiator.sendMessage(Component.text("Lockdown activated. Use /prison lockdown off to end it.", NamedTextColor.GREEN));
        plugin.getLogger().info("Lockdown started by " + initiator.getName());
    }

    public void endLockdown(Player initiator) {
        if (!lockdownActive) {
            initiator.sendMessage(Component.text("There is no active lockdown.", NamedTextColor.RED));
            return;
        }

        lockdownActive = false;

        if (alarmTask != null) {
            alarmTask.cancel();
            alarmTask = null;
        }

        Component message = Component.text("✓ LOCKDOWN LIFTED", NamedTextColor.GREEN)
                .append(Component.newline())
                .append(Component.text("Keycard doors are operational again.", NamedTextColor.GRAY));

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(message);
            p.showTitle(Title.title(
                    Component.text("LOCKDOWN ENDED", NamedTextColor.GREEN),
                    Component.text("Normal operations resumed", NamedTextColor.GRAY),
                    Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(800))
            ));
            p.playSound(p.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1f, 1.2f);
        }

        initiator.sendMessage(Component.text("Lockdown has been lifted.", NamedTextColor.GREEN));
        plugin.getLogger().info("Lockdown ended by " + initiator.getName());
    }

    public void status(Player player) {
        if (lockdownActive) {
            player.sendMessage(Component.text("Lockdown Status: ", NamedTextColor.GRAY)
                    .append(Component.text("ACTIVE", NamedTextColor.DARK_RED)));
        } else {
            player.sendMessage(Component.text("Lockdown Status: ", NamedTextColor.GRAY)
                    .append(Component.text("INACTIVE", NamedTextColor.GREEN)));
        }
    }
}
