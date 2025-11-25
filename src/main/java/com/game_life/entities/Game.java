package com.game_life.entities;

import jakarta.persistence.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Entity(name = "game")
public class Game {



    Grid grid;
    private  int numeroTurni;
    private HashMap <String, int[]> direzioni = new HashMap<>();

    public HashMap<String, int[]> getDirezioni() {
        return direzioni;
    }

    public void setDirezioni(HashMap<String, int[]> direzioni) {
        this.direzioni = direzioni;
    }



    public Game(){

        this.grid = new Grid(10,10);
        this.numeroTurni = 20;
        this.direzioni = inizializzaComandi();

    }


    public HashMap<String, int[]> inizializzaComandi() {
        direzioni.clear();
        direzioni.put("Sinistra", new int[]{-1, 0}); // (x=colonna, y=riga )
        direzioni.put("Destra", new int[]{1, 0});
        direzioni.put("Su", new int[]{0, -1});
        direzioni.put("Giu", new int[]{0, 1});
        return direzioni;
    }


    public Grid getGrid() {
        return grid;
    }

    public void setGrid(Grid grid) {
        this.grid = grid;
    }


    public int getNumeroTurni() {
        return numeroTurni;
    }

    public void setNumeroTurni(int numeroTurni) {
        this.numeroTurni = numeroTurni;
    }



}
