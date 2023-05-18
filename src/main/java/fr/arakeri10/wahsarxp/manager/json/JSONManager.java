package fr.arakeri10.wahsarxp.manager.json;

import fr.arakeri10.wahsarxp.WahsarXP;

import java.io.*;

public class JSONManager {

    public static void createFile(File file) throws IOException {
        if (!file.exists()) {
            if (!file.getParentFile().mkdirs() && !file.createNewFile()) {
                System.out.println("Je n'ai pas pu créer le fichier.");
            }
        }
    }

    public static void DataSave(File file, String data){
        final FileWriter fw;
        try {
            createFile(file);
            fw = new FileWriter(file);
            fw.write(data);
            fw.flush();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String loadContent(File file) {
        if (file.exists()){
            try {
                final BufferedReader reader = new BufferedReader(new FileReader(file));
                final StringBuilder text = new StringBuilder();
                String line;
                while((line = reader.readLine()) != null){
                    text.append(line);
                }
                reader.close();
                return text.toString();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

}
