package com.game_life.service;

import com.game_life.entities.Cell;
import com.game_life.entities.Creature;
import com.game_life.entities.Game;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GameService implements GameServiceImplements {

    private Game game;
    private List<Cell> pedineDaMuovere = new ArrayList<>();
    private List<Cell> pedineMosse = new ArrayList<>();
    private final String CELLA_VUOTA = ".";



    public GameService() {
        this.game = new Game();
    }


    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }



    @Override
    public Cell[][] toArray(Game game, List<Cell> celle){
        Cell[][] griglia = new Cell[game.getGrid().getRighe()][game.getGrid().getColonne()];
        for (Cell cella : game.getGrid().getCelle()) {
            griglia[cella.getY()][cella.getX()] = cella;
        }
        return griglia;
    }

    @Override
    public void stampaGriglia(Game game, List<Cell> celle) {
        Cell[][] griglia = toArray(game, celle);
        for (int righe = 0; righe < game.getGrid().getRighe(); righe++) {
            for (int colonne = 0; colonne < game.getGrid().getColonne(); colonne++) {
                System.out.print(griglia[righe][colonne] + " ");

            }
            System.out.println();
        }
    }


    @Override
    public List<Cell> welcomeIntotheGame(Game game){
        pedineDaMuovere.clear();
        pedineMosse.clear();
        game.getGrid().inizializza();
       return inserisciCreature(game,true);
    }


    //STEP PER BACKEND
   @Override
    public List<Cell> step(Game game) {
            pedineDaMuovere.addAll(search(getGame()));
            while (!pedineDaMuovere.isEmpty()) {
                Cell creatura = pedineDaMuovere.get(0);
                int[] direzioneScelta = getComando(game.getDirezioni());
                int[] comandoValido = isValidCommand(game, direzioneScelta, creatura);

                List<Cell> celle = calcolaMovimento(game, pedineDaMuovere, comandoValido);
                checkIfMove(celle.get(0), celle.get(1));
                pedineMosse.add(creatura);
                pedineDaMuovere.remove(creatura);
            }

        return pedineMosse;
    }

    //STEP PER IL FRONTEND
    @Override
    public List<Cell> step(Game game, int turno) {
        System.out.println("Turno " + turno);
        if(turno== game.getNumeroTurni()){
            inserisciCreature(game,false);
        }

            pedineDaMuovere.addAll(search(getGame()));
            while (!pedineDaMuovere.isEmpty()) {
                Cell creatura = pedineDaMuovere.get(0);
                int[] direzioneScelta = getComando(game.getDirezioni());
                int[] comandoValido = isValidCommand(game, direzioneScelta, creatura);

                List<Cell> celle = calcolaMovimento(game, pedineDaMuovere, comandoValido);
                checkIfMove(celle.get(0), celle.get(1));
                //stampaGriglia(game,celle);
                pedineMosse.add(creatura);
                pedineDaMuovere.remove(creatura);

        }



        return pedineMosse;
    }

    @Override
    public List<Cell> search(Game game) {
        List<Cell> pedineDaspostare = new ArrayList<>();
        for (Cell cella : game.getGrid().getCelle()) {
            if (!cella.getCreature().getValore().equals(".") && !cella.getCreature().getValore().equals("#") && !cella.getCreature().getValore().equalsIgnoreCase("o")) {
                pedineDaspostare.add(cella);
            }
        }
        return pedineDaspostare;
    }

    @Override
    public int[] isValidCommand(Game game, int[] comando, Cell creatura) {
        boolean valido = false;

        while (!valido) {
                valido = true;
                int x = creatura.getX() + comando[0];
                int y = creatura.getY() + comando[1];
            System.out.println("Verifico se posso muovere " + creatura + " in posizione [x]=" + creatura.getX() + ",[y]=" + creatura.getY() +
                    " verso la posizione [x]=" + x + ",[y]=" + y);

                if (!checkIsInGrid(game,x,y)) {

                    System.out.println("Si, sei fuori dalla griglia. Nuovo comando..");
                    comando = getComando(game.getDirezioni());
                    valido = false;

                }
            System.out.println("Muovo creatura/e");
            }

        return comando;
    }

    @Override
    public int[] getComando(HashMap<String, int[]> direzioni) {
        List<String> chiavi = new ArrayList<>(direzioni.keySet());
        String comando = chiavi.get(new Random().nextInt(chiavi.size()));
        System.out.println("Direzione: " + comando);
        return direzioni.get(comando);

    }


    @Override
    public boolean checkIsInGrid(Game game,int posX, int posY) {
        if ((posX >= 0 && posX < game.getGrid().getColonne()) && (posY >= 0 && posY < game.getGrid().getRighe())) {
            return true;
        }
        return false;
    }

    @Override
    public List<Cell> searchVoidCell(Game game) {
        List<Cell> celleVuote = new ArrayList<>();
        for (Cell c : game.getGrid().getCelle()) {
            if (c.getCreature().getValore().equals(CELLA_VUOTA)) {
                celleVuote.add(c);
            }
        }
        return celleVuote;
    }


    @Override
    public List<Cell> calcolaMovimento(Game game, List<Cell> pedineDaMuovere, int[] comando) {
        ArrayList<Cell> celle = new ArrayList<>();

        if (pedineDaMuovere.isEmpty()) {
            System.out.println("Non ci sono creature da muovere");
        } else {
            //mi salvo le posioni vecchie e le nuove
            int vecchiaPosizioneX = pedineDaMuovere.get(0).getX();
            int vecchiaPosizioneY = pedineDaMuovere.get(0).getY();
            int nuovaPosizioneX = pedineDaMuovere.get(0).getX() + comando[0];
            int nuovaPosizioneY = pedineDaMuovere.get(0).getY() + comando[1];


                Cell destinazione = game.getGrid().getCella(nuovaPosizioneX, nuovaPosizioneY);
                Cell origine = game.getGrid().getCella(vecchiaPosizioneX, vecchiaPosizioneY);

                if (destinazione == null || origine == null) {
                    System.out.println("la cella di origine o destinazione è null");
                }
                celle.add(origine);
                celle.add(destinazione);



        }
        return celle;
    }


    public void checkIfMove(Cell origine, Cell destinazione) {
        //CASO %
        if (origine.getCreature().getValore().equals("%")) {
            // % non si muove perchè incontra O/#
            if (destinazione.getCreature().getValore().equalsIgnoreCase("o") || destinazione.getCreature().getValore().equalsIgnoreCase("#")) {
                System.out.println(origine.getCreature().getValore() + " non può muoversi in posizione [x]=" + destinazione.getX() + ",[y]=" + destinazione.getY() + " perchè incontra O o #");
                // % mangia @ o prende il posto vacante
            } else if (destinazione.getCreature().getValore().equals("@") || destinazione.getCreature().getValore().equals(".")) {
                System.out.println(origine.getCreature().getValore() + " si è mosso in posizione [x]=" + destinazione.getX() + ",[y]=" + destinazione.getY()
                        + " prendendo la posizione di " + destinazione.getCreature().getValore());

                destinazione.setCreature(new Creature("%"));
                origine.setCreature(new Creature("."));


            }
        //CASO @
        } else if (origine.getCreature().getValore().equals("@")) {
            //@ non si muove perchè incontra O/@
            if (destinazione.getCreature().getValore().equalsIgnoreCase("o") || destinazione.getCreature().getValore().equalsIgnoreCase("@")) {
                System.out.println(origine.getCreature().getValore() + " non può muoversi in posizione [x]=" + destinazione.getX() + ",[y]=" + destinazione.getY() + " perchè incontra O o @");
                //@ mangia # o prende il posto vacante
            } else if (destinazione.getCreature().getValore().equals("#") || destinazione.getCreature().getValore().equals(".")) {
                System.out.println(origine.getCreature().getValore() + " si è mosso in posizione [x]=" + destinazione.getX() + ",[y]=" + destinazione.getY()
                        + " prendendo la posizione di " + destinazione.getCreature().getValore());

                destinazione.setCreature(new Creature("@"));
                origine.setCreature(new Creature("."));
                //@ viene mangiata da %
            } else if (destinazione.getCreature().getValore().equals("%")) {
                System.out.println("@ viene mangiata da " + destinazione.getCreature().getValore());
                destinazione.setCreature(new Creature("%"));
                origine.setCreature(new Creature("."));

            }
        }
    }


    @Override
    public List<Cell> inserisciCreature(Game game, boolean inizializza) {
        List<Cell> cellePiene = new ArrayList<>();

        // Inizializzo la lista diversamente se sono in fase inizale di riempimento della griglia oppure dopo n turni
        List<Creature> creature = inizializza ?
                List.of(new Creature("@"), new Creature("%"), new Creature("#"), new Creature("O"))
                : List.of(new Creature("@"), new Creature("%"), new Creature("#"));

        Random random = new Random();
        //cerco quali sono le celle vuote
        List<Cell> celleVuote = searchVoidCell(getGame());

        if (celleVuote.isEmpty()) {
            System.out.println("Nessuna cella vuota: non posso inserire creature.");
        } else {
            //genero almeno 1 creatura casuale in base al numero di celle vuote
            int nCreature = random.nextInt(celleVuote.size()) + 1;


            int inserite = 0;
            while (inserite < nCreature) {
                //seleziono una cella casuale VUOTA nella lista celle vuote
                Cell cellaCasuale = celleVuote.get(random.nextInt(celleVuote.size()));
                //seleziono una creatura casuale tra quelle disponibili
                Creature creaturaCasuale = creature.get(random.nextInt(creature.size()));

                cellaCasuale.setCreature(creaturaCasuale);
                inserite++;
                System.out.println(creaturaCasuale.getValore() + " è in posizione [x]=" + cellaCasuale.getX() + ",[y]=" + cellaCasuale.getY());
                cellePiene.add(cellaCasuale);
                celleVuote.remove(cellaCasuale);
            }

        }
        System.out.println("Ho aggiunto le creature");
        System.out.println();
        stampaGriglia(game, cellePiene);
        return cellePiene;
    }



}

