package net.fusebox.usekillmessages.listener;

import net.fusebox.usekillmessages.UseKillMessages;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import xyz.refinedev.cosmetics.cosmetics.killmessages.KillMessageType;
import xyz.refinedev.cosmetics.pxCosmetics;

public class DeathListener implements Listener {

    private final UseKillMessages plugin;

    public DeathListener(UseKillMessages plugin) {
        this.plugin = plugin;
    }

    private boolean isVictimFirst(String message) {
        return message.endsWith(" by")
                || message.endsWith(" from")
                || message.endsWith(" for")
                || message.endsWith(" with");
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (!plugin.getConfig().getBoolean("custom-kill-messages.enabled")) return;

        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        if (killer != null) {
            if (plugin.getConfig().getBoolean("custom-kill-messages.suppress-vanilla-death-messages")) {
                event.setDeathMessage(null);
            }

            KillMessageType type = pxCosmetics.getInstance()
                    .getProfileHandler()
                    .getProfile(killer.getUniqueId())
                    .getKillMessageType();

            String raw = null;
            if (type != null && type != KillMessageType.NONE) {
                raw = KillMessageType.drawRandom(type);
            }

            String message;
            if (raw != null && !raw.isEmpty()) {
                message = raw;
            } else if (plugin.getConfig().getBoolean("custom-kill-messages.default-kill-message.enabled")) {
                message = plugin.getConfig().getString("custom-kill-messages.default-kill-message.message");
            } else {
                message = null;
            }

            if (message != null && !message.isEmpty()) {
                if (raw != null && !raw.isEmpty()) {
                    String formatKey = isVictimFirst(raw) ? "custom-kill-messages.formats.victim-first" : "custom-kill-messages.formats.killer-first";
                    String format = plugin.getConfig().getString(formatKey);
                    if (format != null && !format.isEmpty()) {
                        message = format.replace("{message}", raw);
                    }
                }
                message = message
                        .replace("{KILLER}", killer.getName())
                        .replace("{killer}", killer.getName())
                        .replace("{Killer}", killer.getName())
                        .replace("%killer%", killer.getName())
                        .replace("%KILLER%", killer.getName())
                        .replace("<killer>", killer.getName())
                        .replace("<KILLER>", killer.getName())
                        .replace("$killer", killer.getName())
                        .replace("$KILLER", killer.getName())
                        .replace("[killer]", killer.getName())
                        .replace("[KILLER]", killer.getName())
                        .replace("{player}", killer.getName())
                        .replace("%player%", killer.getName())
                        .replace("{attacker}", killer.getName())
                        .replace("{slayer}", killer.getName())
                        .replace("{VICTIM}", victim.getName())
                        .replace("{victim}", victim.getName())
                        .replace("{Victim}", victim.getName())
                        .replace("%victim%", victim.getName())
                        .replace("%VICTIM%", victim.getName())
                        .replace("<victim>", victim.getName())
                        .replace("<VICTIM>", victim.getName())
                        .replace("$victim", victim.getName())
                        .replace("$VICTIM", victim.getName())
                        .replace("[victim]", victim.getName())
                        .replace("[VICTIM]", victim.getName())
                        .replace("{target}", victim.getName())
                        .replace("%target%", victim.getName())
                        .replace("{dead}", victim.getName())
                        .replace("%dead%", victim.getName())
                        .replace("{defender}", victim.getName())
                        .replace("{slain}", victim.getName())
                        .replace("{killed}", victim.getName());

                message = ChatColor.translateAlternateColorCodes('&', message);

                String broadcastMode = plugin.getConfig().getString("custom-kill-messages.broadcast-mode", "ALL");
                switch (broadcastMode.toUpperCase()) {
                    case "KILLER_ONLY":
                        killer.sendMessage(message);
                        break;
                    case "VICTIM_ONLY":
                        victim.sendMessage(message);
                        break;
                    case "KILLER_VICTIM":
                        killer.sendMessage(message);
                        victim.sendMessage(message);
                        break;
                    default:
                        plugin.getServer().broadcastMessage(message);
                        break;
                }
            }

            if (plugin.getConfig().getBoolean("custom-kill-messages.play-kill-effects")) {
                pxCosmetics.getInstance().playKillEffect(killer);
            }
        } else {
            if (!plugin.getConfig().getBoolean("custom-kill-messages.show-non-player-death-messages")) {
                event.setDeathMessage(null);
            }
        }
    }
}