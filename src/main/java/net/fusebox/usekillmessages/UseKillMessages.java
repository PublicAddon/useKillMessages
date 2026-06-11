package net.fusebox.usekillmessages;

import net.fusebox.usekillmessages.listener.DeathListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class UseKillMessages extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
    }

    @Override
    public void onDisable() {
    }
}
