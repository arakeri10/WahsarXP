package fr.wahsarcraft.wahsarxp.manager.json;

import org.bukkit.entity.Player;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;

public class JSONManager {

    public static String ReturnPath(){
        return "world/wahsar/xp/";
    }

    public static void NewPlayer(File file, Player player){

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("UUID", player.getUniqueId().toString());
        jsonObject.put("Levels", 0);
        jsonObject.put("exp", 0.0);

        try {
            file.createNewFile();
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(jsonObject.toString());
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static long getSAOLevels(Player player){
        File file = new File(ReturnPath() + player.getUniqueId() + ".json");
        JSONParser jsonParser = new JSONParser();

        try (FileReader fileReader = new FileReader(file)){

            JSONObject obj = (JSONObject) jsonParser.parse(fileReader);
            long result = (long) obj.get("Levels");
            return result;

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }


    }

    public static double getSAOExp(Player player) {
        File file = new File(ReturnPath() + player.getUniqueId() + ".json");
        JSONParser jsonParser = new JSONParser();

        try (FileReader fileReader = new FileReader(file)){

            JSONObject obj = (JSONObject) jsonParser.parse(fileReader);
            double result = (double) obj.get("exp");
            return result;

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void UpdatePlayer(File file, Player player, int levels, float exp){
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("UUID", player.getUniqueId().toString());
        jsonObject.put("Levels", levels);
        jsonObject.put("exp", exp);
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(jsonObject.toString());
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
