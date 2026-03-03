package tema_10.ejercicio_23;

import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, Integer> peones = new HashMap<>();
        int puntos = 0;
        peones.put("dama", 9);
        peones.put("torre", 5);
        peones.put("alfil", 3);
        peones.put("caballo", 3);
        peones.put("peon", 1);
        ArrayList<Ficha> piezas = new ArrayList<>();
        piezas.add(new Ficha("dama"));
        piezas.add(new Ficha("torre"));
        piezas.add(new Ficha("torre"));
        piezas.add(new Ficha("alfil"));
        piezas.add(new Ficha("alfil"));
        piezas.add(new Ficha("caballo"));
        piezas.add(new Ficha("caballo"));
        for (int i = 0; i < 8; i++) {
            piezas.add(new Ficha("peon"));
        }
        int jugada = (int)(Math.random()*16);
        ArrayList<Ficha> piezasJugada = new ArrayList<>();
        for (int i = 0; i < jugada; i++) {
            int indice = (int)(Math.random()*piezas.size());
            piezasJugada.add(piezas.remove(indice));
        }
        System.out.println("======================================");
        System.out.println("   Fichas capturadas por el jugador   ");
        System.out.println("======================================");
        for (Ficha ficha : piezasJugada) {
            String fichaString = ficha.getPieza().substring(0, 1).toUpperCase() + ficha.getPieza().substring(1);
            int puntosFicha = peones.get(ficha.getPieza());
            puntos += puntosFicha;
            System.out.printf("   %-8s (%d Peones)%n", fichaString, puntosFicha);
        }
        System.out.println("======================================");
        System.out.printf("   Puntos totales: %d%n", puntos);
        System.out.println("======================================");
    }
}
