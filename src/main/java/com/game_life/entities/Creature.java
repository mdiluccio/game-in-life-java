package com.game_life.entities;

import jakarta.persistence.Entity;

@Entity(name = "creatures")
public class Creature {

    private String valore;

    public Creature(String valore) {
        this.valore = valore;
    }

    public String getValore() {
        return valore;
    }

    public void setValore(String valore) {
        this.valore = valore;
    }


}
