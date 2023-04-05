package fr.wahsarcraft.wahsarxp.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.logging.Level;

import static org.bukkit.Bukkit.getLogger;
import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.*;
import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.UpdatePlayer;

public class SAOXpRemove implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (sender instanceof ConsoleCommandSender) {

            Player player = Bukkit.getPlayer(args[1]);
            File file = new File(ReturnPath() + player.getUniqueId() + ".json");

            if (args.length == 3) {

                int player_level = Math.toIntExact(getSAOLevels(player));
                float player_exp = (float) getSAOExp(player);

                if (args[0].toLowerCase().equals("levels")) {

                    int level = Integer.parseInt(args[2]);
                    player_level -= level;
                    player.setLevel(player_level);
                    UpdatePlayer(file, player, player_level, player_exp);


                } else if (args[0].toLowerCase().equals("exp")) {

                    float exp = Float.parseFloat(args[2]);
                    player_exp -= exp;

                    if (player_exp < 0) {

                        player.setLevel(player.getLevel() - 1);
                        player_level -= 1;
                        player_exp = 1000 + player_exp;
                    }

                    UpdatePlayer(file, player, player_level, player_exp);

                }
            } else {
                getLogger().log(Level.INFO, "ERROR : Pas assez ou trop d'arguments. \n Exemple : /SAOXpGive [type (levels ou exp)] [player] [amount] ");
            }

        }
        return true;
    }
}
