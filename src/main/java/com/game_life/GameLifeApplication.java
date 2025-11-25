package com.game_life;

import com.game_life.controller.GameController;
import com.game_life.entities.Cell;
import com.game_life.entities.Game;
import com.game_life.service.GameService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class GameLifeApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(GameLifeApplication.class, args);

        GameController controller = context.getBean(GameController.class);
        GameService gameService = context.getBean(GameService.class);
        Scanner scanner = new Scanner(System.in);


        //COMMENTATO PER TEST LATO FRONT END
       /*System.out.println();
        System.out.println("richiesta su localhost:8080/initialize1");
        List<Cell> cretureCreate = controller.startBackend();
        System.out.println();
        System.out.println("GRIGLIA");
        gameService.stampaGriglia(gameService.getGame(), cretureCreate);
        int numeroTurno = 0;
        int maxTurni = gameService.getGame().getNumeroTurni();
        boolean termina = false;

        while (!termina) {
            termina = true;

            while (numeroTurno < maxTurni) {
                numeroTurno++;

                System.out.println("-------------------------------------------------------------------------------");
                System.out.println("Turno " + numeroTurno);
                System.out.println("richiesta su localhost:8080/step1");

                List<Cell> creatureAggiornate = controller.stepBackend();

                if (numeroTurno == maxTurni) {
                    System.out.println();
                    System.out.println("GRIGLIA");

                    gameService.stampaGriglia(gameService.getGame(), creatureAggiornate);
                    System.out.println("Terminati i " + numeroTurno + " turni.");
                    System.out.println("Vuoi ricominciare una nuova partita o continuare questa in corso? (nuova/continua/esci)");
                    String risposta = scanner.nextLine();
                    switch (risposta) {
                        case "nuova":
                            termina = true;
                            numeroTurno = 0;
                            List<Cell> celleVuote = controller.resetBackEnd();
                            gameService.stampaGriglia(gameService.getGame(), celleVuote);
                            controller.start();
                            break;
                        case "continua":
                            termina = false;
                            System.out.println("Aggiungo nuove creature");
                            System.out.println("Turno " + numeroTurno);
                            gameService.inserisciCreature(gameService.getGame(),false);
                            numeroTurno=0;
                            break;
                        case "esci":
                            termina = true;
                            System.out.println("Sto uscendo dal gioco...");
                            System.exit(0);
                            scanner.close();
                            break;
                    }

                }

            }

        }*/

    }


}
