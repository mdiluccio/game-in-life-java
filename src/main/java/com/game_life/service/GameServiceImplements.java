package com.game_life.service;

import com.game_life.entities.Cell;
import com.game_life.entities.Game;
import java.util.HashMap;
import java.util.List;


public interface GameServiceImplements {


    List<Cell> welcomeIntotheGame(Game game);

    //step per il front end
    List<Cell> step(Game game, int turno);

    //step solo backend gestito nel main
    List<Cell> step(Game game);

    List<Cell> search(Game game);
    List<Cell> searchVoidCell(Game game);

    int [] getComando (HashMap<String, int[]> direzioni);
    List<Cell> calcolaMovimento(Game game, List<Cell> pedine, int[] comando);
    int[] isValidCommand(Game game,  int[] comando, Cell creatura);

    void checkIfMove(Cell origine, Cell destinazione);
    boolean checkIsInGrid(Game game, int posX, int posY);

    List<Cell> inserisciCreature(Game game,boolean inizializza);

    void stampaGriglia(Game game, List<Cell> celle);
    //step solo backend gestito nel main

    Cell[][] toArray(Game game, List<Cell> celle);


}
