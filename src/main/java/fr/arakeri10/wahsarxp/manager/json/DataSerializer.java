package fr.arakeri10.wahsarxp.manager.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.wahsarxp.manager.player.Data;

public class DataSerializer {

    private final Gson gson;

    public DataSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Data data){
        return this.gson.toJson(data);
    }

    public Data deserialize(String json){
        return this.gson.fromJson(json, Data.class);
    }
}
