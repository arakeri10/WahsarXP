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


public class SAOXpReset implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (sender instanceof Player || sender instanceof ConsoleCommandSender){
            if (args.length == 1){
                Player player = (Player) sender;
                Player user = Bukkit.getPlayer(args[0]);
                File file = new File(ReturnPath() + user.getUniqueId() + ".json");
                UpdatePlayer(file, player, 0, 0);
                user.setLevel(0);
                user.setExp(0);
                player.sendMessage("Vous avez bien reset les levels de " + user.getDisplayName());
                getLogger().log(Level.INFO, "Vous avez bien reset les levels de " + user.getDisplayName());
            } else {
                Player player = (Player) sender;
                File file = new File(ReturnPath() + player.getUniqueId() + ".json");
                UpdatePlayer(file, player, 0, 0);
                player.setLevel(0);
                player.setExp(0);
                player.sendMessage("Vous avez bien reset vos levels !");
            }

        }
        return true;
    }
}
