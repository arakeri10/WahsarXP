package fr.arakeri10.wahsarxp.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import fr.arakeri10.wahsarxp.WahsarXP;
import fr.arakeri10.wahsarxp.manager.player.Data;
import org.bukkit.entity.Player;

import java.io.File;

import static fr.arakeri10.wahsarxp.manager.json.JSONManager.DataSave;
import static fr.arakeri10.wahsarxp.manager.json.JSONManager.loadContent;

public class RemoveXp {

    private final WahsarXP plugin;

    public RemoveXp(WahsarXP plugin){

        this.plugin = plugin;
    }

    @Command(
            aliases = {"Levels", "levels", "level", "Level"},
            desc = "",
            perms = "",
            usage = ""
    )
    public void levels(@Sender Player player, Player target, int amount){
        File file = new File(this.plugin.getDirectory(), target.getUniqueId() + ".json");
        Data data = this.plugin.getDataSerializer().deserialize(loadContent(file));
        data.removeLevels(amount);
        DataSave(file, this.plugin.getDataSerializer().serialize(data));
        player.sendMessage(
                "§a§l Vous avez ajouter " + amount + " levels a " + target + ".\n");

    }

    @Command(
            aliases = {"xp", "xps", "exp", "exps"},
            desc = "",
            perms = "",
            usage = ""
    )
    public void XP(@Sender Player player, Player target, float amount){
        File file = new File(this.plugin.getDirectory(), target.getUniqueId() + ".json");
        Data data = this.plugin.getDataSerializer().deserialize(loadContent(file));
        data.removeXp(amount);
        if (data.getXp() < 0) {
            data.removeLevels(1);
            target.setLevel(data.getLevels());
            data.addXp(1000);
        }
        DataSave(file, this.plugin.getDataSerializer().serialize(data));
        player.sendMessage(
                "§a§l Vous avez ajouter " + amount + " exp a " + target + ".\n");
    }
}
