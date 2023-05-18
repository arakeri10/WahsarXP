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

public class AddXp {

    private final WahsarXP plugin;

    public AddXp(WahsarXP plugin){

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
        data.addLevels(amount);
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
        data.addXp(amount);
        if (data.getXp() >= 1000) {
            data.addLevels(1);
            target.setLevel(data.getLevels());
            data.removeXp(1000);
        }
        DataSave(file, this.plugin.getDataSerializer().serialize(data));
        player.sendMessage(
                "§a§l Vous avez ajouter " + amount + " exp a " + target + ".\n");
    }
}
