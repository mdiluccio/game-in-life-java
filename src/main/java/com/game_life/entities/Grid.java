package com.game_life.entities;

import java.util.ArrayList;
import java.util.List;

public class Grid {

    private int colonne;
    private int righe;
    private List<Cell> celle;

    public Grid(int colonne, int righe) {
        this.colonne = colonne;
        this.righe = righe;
        this.celle =  inizializza();
    }

    public List<Cell> inizializza(){
        List<Cell> celle = new ArrayList<>();
        Creature  vuoto = new Creature(".");
        for(int righe=0; righe< getRighe(); righe++){
            for(int colonne=0; colonne<getColonne(); colonne++){
                celle.add(new Cell(colonne,righe,vuoto));
            }
        }
        setCelle(celle);
        return celle;

    }

    public Cell getCella(int x, int y){
        for(Cell c: getCelle()){
            if(c.getX()==x && c.getY()==y){
                return c;
            }
        }
        return null;
    }

    public int getColonne() {
        return colonne;
    }

    public void setColonne(int colonne) {
        this.colonne = colonne;
    }

    public int getRighe() {
        return righe;
    }

    public void setRighe(int righe) {
        this.righe = righe;
    }

    public List<Cell> getCelle() {
        return celle;
    }

    public void setCelle(List<Cell> celle) {
        this.celle = celle;
    }
}
