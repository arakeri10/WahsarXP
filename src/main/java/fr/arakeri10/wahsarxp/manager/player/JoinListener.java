package fr.arakeri10.wahsarxp.manager.player;

import fr.arakeri10.wahsarxp.WahsarXP;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.io.File;

import static fr.arakeri10.wahsarxp.manager.json.JSONManager.DataSave;

public class JoinListener implements Listener{

    private final WahsarXP plugin;
    public JoinListener(WahsarXP plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e){
        Player player = e.getPlayer();
        File file = new File(this.plugin.getDirectory(), player.getUniqueId() + ".json");
        if (!file.exists()){
            Data data = new Data(player.getUniqueId(), 0, 0.0F);
            String player_data = this.plugin.getDataSerializer().serialize(data);
            DataSave(file, player_data);
        }
    }
}
