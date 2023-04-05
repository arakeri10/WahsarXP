package fr.wahsarcraft.wahsarxp;

import org.bukkit.plugin.java.JavaPlugin;
import fr.wahsarcraft.wahsarxp.commands.*;
import fr.wahsarcraft.wahsarxp.manager.player.JoinListener;

import java.io.File;
import java.util.logging.Level;

import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.ReturnPath;


public final class WahsarCraftXP extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().log(Level.INFO, "WahsarXP Loaded");


        getCommand("wahsarxpgive").setExecutor(new SAOXpGive());
        getCommand("wahsarxpremove").setExecutor(new SAOXpRemove());
        getCommand("wahsarxpreset").setExecutor(new SAOXpReset());
        getCommand("wahsartxp").setExecutor(new SAOXpView());



        File file = new File(ReturnPath());
        if (!file.exists()){
            file.mkdirs();
        }

        getServer().getPluginManager().registerEvents(new JoinListener(), this);

    }

    @Override
    public void onDisable() {
        getLogger().log(Level.INFO, "WahsarXP UnLoaded");

    }
}
