package fr.wahsarcraft.wahsarxp.manager.player;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.io.File;

import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.NewPlayer;
import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.ReturnPath;

public class JoinListener implements Listener{

    @EventHandler
    public void onJoin(PlayerJoinEvent e){
        Player player = e.getPlayer();
        File file = new File(ReturnPath() + player.getUniqueId() + ".json");
        if (!file.exists()){
            NewPlayer(file, player);
        }
    }
}
