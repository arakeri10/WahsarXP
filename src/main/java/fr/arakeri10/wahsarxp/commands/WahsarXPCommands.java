package fr.arakeri10.wahsarxp.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import app.ashcon.intake.parametric.annotation.Maybe;
import fr.arakeri10.wahsarxp.WahsarXP;
import fr.arakeri10.wahsarxp.manager.player.Data;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.io.File;

import static fr.arakeri10.wahsarxp.manager.json.JSONManager.loadContent;

public class WahsarXPCommands {

    private final WahsarXP plugin;

    public WahsarXPCommands(WahsarXP plugin) {

        this.plugin = plugin;
    }

    @Command(
            aliases = "",
            desc = "",
            perms = "",
            usage = ""
    )
    public void viewn(@Sender Player player) {
        File file = new File(this.plugin.getDirectory(), player.getUniqueId() + ".json");

        Data data = this.plugin.getDataSerializer().deserialize(loadContent(file));
        player.sendMessage(
                "§2§l§m========[ §2§1SAOXP §2§l§m]========\n" +
                        "§r \n" +
                        "§7Niveau : §a" + data.getLevels() + "\n" +
                        "§7Progression : §a" + data.getXp() + "§7/§a1000 §7( §a" + data.getXp() / 10 + "§7%)\n \n" +
                        "§2§l§m========================");
    }

    @Command(
            aliases = "view",
            desc = "",
            perms = "",
            usage = ""
    )
    public void view(@Sender Player player, Player target) {
        File file = new File(this.plugin.getDirectory(), target.getUniqueId() + ".json");

        Data data = this.plugin.getDataSerializer().deserialize(loadContent(file));
        player.sendMessage(
                "§2§1§m========[ §2§1SAOXP §2§1§m]========\n" +
                        "§r \n" +
                        "§7Niveau : §a" + data.getLevels() + "\n" +
                        "§7Progression : §a" + data.getXp() + "§7/§a1000 §7( §a" + data.getXp() / 10 + "§7%)\n \n" +
                        "§2§1§m========================");


    }


}
