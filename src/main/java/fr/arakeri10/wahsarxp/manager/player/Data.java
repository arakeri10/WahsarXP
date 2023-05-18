package fr.arakeri10.wahsarxp.manager.player;

import java.util.UUID;

public class Data {

    private final UUID uuid;
    private int levels;
    private float xp;

    public Data(UUID uuid, int Levels, float xp){

        this.uuid = uuid;
        this.levels = Levels;
        this.xp = xp;
    }

    public UUID getUuid() {
        return uuid;
    }

    public int getLevels() {
        return levels;
    }

    public float getXp() {
        return xp;
    }

    public void setLevels(int levels) {
        this.levels = levels;
    }

    public void setXp(float xp) {
        this.xp = xp;
    }

    public void addLevels(int levels) {
        this.levels += levels;
    }

    public void addXp(float xp) {
        this.xp += xp;
    }

    public void removeLevels(int levels) {
        this.levels -= levels;
    }

    public void removeXp(float xp) {
        this.xp -= xp;
    }
}
