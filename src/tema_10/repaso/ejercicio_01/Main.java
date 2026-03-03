package tema_10.repaso.ejercicio_01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Jugador, String> jugadores = new HashMap<>();
        Jugador j1 = new Jugador("ABC0123", "Ju4nma", 67);
        Jugador j2 = new Jugador("GTN4554", "Ch1cote", 100);
        Jugador j3 = new Jugador("HHH0018", "Paquit0", 33);

        Jugador j1Duplicado = new Jugador("ABC0123", "M4nuel", 88);

        jugadores.put(j1, "Oro");
        jugadores.put(j2, "Plata");
        jugadores.put(j3, "Bronce");
        jugadores.put(j1Duplicado, "Duplicado");

        System.out.println("Total de jugadores: "+jugadores.size());
        System.out.println("=====================\n");

        ArrayList<Jugador> listaJugadores = new ArrayList<>(jugadores.keySet());

        Collections.sort(listaJugadores);

        for (Jugador jugador : listaJugadores) {
            System.out.println(jugador);
        }
    }
}
