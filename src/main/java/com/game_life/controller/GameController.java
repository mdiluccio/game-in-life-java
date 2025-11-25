package com.game_life.controller;

import com.game_life.entities.Cell;
import com.game_life.entities.Game;
import com.game_life.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "http://localhost:4200")
public class GameController {

    private GameService gameService;

    @Autowired
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    //api solo per il backend chiamato nel main
    @GetMapping("/initialize1")
    public List<Cell> startBackend(){
        return gameService.welcomeIntotheGame(gameService.getGame());
    }

    //api che viene chiamato dal frontend
    @GetMapping("/initialize")
    public Cell[][] start(){
        List<Cell> celle = gameService.welcomeIntotheGame(gameService.getGame());
        //gameService.stampaGriglia(gameService.getGame(),celle);
        return gameService.toArray(gameService.getGame(), celle);
    }

    
    //api che viene chiamato dal frontend
    @GetMapping("/step/{turno}")
    public Cell[][] step(@PathVariable int turno){
        List<Cell> celle =gameService.step(gameService.getGame(), turno);
        gameService.stampaGriglia(gameService.getGame(),celle);
        return gameService.toArray(gameService.getGame(), celle);


    }
    //api solo per il backend chiamato nel main
    @GetMapping("/step1")
    public List<Cell> stepBackend(){
        return gameService.step(gameService.getGame());


    }




    //api che viene chiamato dal frontend
    @GetMapping("/reset")
    public Cell[][] reset(){
        List<Cell> celle =gameService.getGame().getGrid().inizializza();
        return  gameService.toArray(gameService.getGame(), celle);
    }
    //api solo per il backend chiamato nel main
    @GetMapping("/reset1")
    public List<Cell> resetBackEnd(){
        return  gameService.getGame().getGrid().inizializza();
    }


}
