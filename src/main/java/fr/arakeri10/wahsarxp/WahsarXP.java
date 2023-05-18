package fr.arakeri10.wahsarxp;

import app.ashcon.intake.bukkit.BukkitIntake;
import app.ashcon.intake.bukkit.graph.BasicBukkitCommandGraph;
import app.ashcon.intake.fluent.DispatcherNode;
import fr.arakeri10.wahsarxp.commands.AddXp;
import fr.arakeri10.wahsarxp.commands.ClearXP;
import fr.arakeri10.wahsarxp.commands.RemoveXp;
import fr.arakeri10.wahsarxp.commands.WahsarXPCommands;
import fr.arakeri10.wahsarxp.manager.json.DataSerializer;
import org.bukkit.plugin.java.JavaPlugin;
import fr.arakeri10.wahsarxp.manager.player.JoinListener;

import java.io.File;
import java.util.logging.Level;


public final class WahsarXP extends JavaPlugin {

    File directory;
    DataSerializer dataSerializer;


    @Override
    public void onEnable() {

        this.directory = new File("wahsarcraft/xp");
        this.dataSerializer = new DataSerializer();
        getLogger().log(Level.INFO, "WahsarXP Loaded");


        if (!this.directory.exists()){
            this.directory.mkdirs();
        }

        getServer().getPluginManager().registerEvents(new JoinListener(this), this);

        BasicBukkitCommandGraph cmdGraph = new BasicBukkitCommandGraph();


        DispatcherNode XPNode = cmdGraph.getRootDispatcherNode().registerNode("WahsarXP");

        DispatcherNode Admin = XPNode.registerNode("Admin");

        Admin.registerNode("Add").registerCommands(new AddXp(this));
        Admin.registerNode("Remove").registerCommands(new RemoveXp(this));
        Admin.registerCommands(new ClearXP(this));


        XPNode.registerCommands(new WahsarXPCommands(this));

        BukkitIntake bukkitIntake = new BukkitIntake(this, cmdGraph);
        bukkitIntake.register();

    }


    /*@Override
    public void onDisable() {
        getLogger().log(Level.INFO, "WahsarXP UnLoaded");

    }*/

    public File getDirectory() {
        return directory;
    }

    public DataSerializer getDataSerializer() {
        return dataSerializer;
    }
}
