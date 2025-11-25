package com.game_life.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity(name = "cells")
public class Cell {

    private int x; //colonna
    private int y; //riga
    @OneToOne
    private Creature creature;

    public Cell(int x, int y, Creature creature) {
        this.x= x;
        this.y = y;
        this.creature = creature;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Creature getCreature() {
        return creature;
    }

    public void setCreature(Creature creature) {
        this.creature = creature;
    }

    @Override
    public String toString() {
        return String.join("  ", creature.getValore());
    }
}
