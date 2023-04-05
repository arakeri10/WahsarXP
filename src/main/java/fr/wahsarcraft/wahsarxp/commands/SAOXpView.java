package fr.wahsarcraft.wahsarxp.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.getSAOExp;
import static fr.wahsarcraft.wahsarxp.manager.json.JSONManager.getSAOLevels;

public class SAOXpView implements CommandExecutor {



    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (sender instanceof Player){
            if (args.length == 0){
                Player player = (Player) sender;
                int player_level = Math.toIntExact(getSAOLevels(player));
                float player_exp = (float) getSAOExp(player);
                player.sendMessage(
                         ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "" + ChatColor.STRIKETHROUGH + "========[" + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + " SAOXP " + ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "" + ChatColor.STRIKETHROUGH + "]========\n" +
                                 ChatColor.RESET + " \n" +
                                ChatColor.GRAY + "Niveau : " + ChatColor.GREEN + player_level + "\n" +
                                ChatColor.GRAY + "Progression : " + ChatColor.GREEN + player_exp + ChatColor.GRAY + "/" + ChatColor.GREEN + "1000 " + ChatColor.GRAY + "(" + ChatColor.GREEN + player_exp/10 + ChatColor.GRAY + "%)\n \n" +
                                 ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "" + ChatColor.STRIKETHROUGH +"========================");
            }
        }
        return true;
    }
}
