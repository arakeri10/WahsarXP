package fr.arakeri10.wahsarxp.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import app.ashcon.intake.parametric.annotation.Maybe;
import fr.arakeri10.wahsarxp.WahsarXP;
import fr.arakeri10.wahsarxp.manager.player.Data;
import org.bukkit.entity.Player;

import java.io.File;

import static fr.arakeri10.wahsarxp.manager.json.JSONManager.DataSave;
import static fr.arakeri10.wahsarxp.manager.json.JSONManager.loadContent;

public class ClearXP {

    private final WahsarXP plugin;

    public ClearXP(WahsarXP plugin){

        this.plugin = plugin;
    }

    @Command(
            aliases = "clear",
            desc = "",
            perms = "",
            usage = ""
    )
    public void clear(@Sender Player player, Player target){

        File file = new File(this.plugin.getDirectory(), target.getUniqueId() + ".json");
        Data data = this.plugin.getDataSerializer().deserialize(loadContent(file));
        data.setLevels(0);
        data.setXp(0);
        DataSave(file, this.plugin.getDataSerializer().serialize(data));
        player.sendMessage(
                "§a§l Vous avez clear le niveau de " + target + ".\n");


    }
}
