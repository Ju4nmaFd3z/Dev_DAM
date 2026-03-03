package tema_10.ejercicio_12;

import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        ArrayList<Carta> cartas = new ArrayList<>();
        for (String palo : Carta.palos) {
            for (String carta : Carta.cartas) {
                cartas.add(new Carta(carta, palo));
            }
        }
        HashMap<String, Integer> valores = new HashMap<>();
        valores.put("as", 11);
        valores.put("3", 10);
        valores.put("sota", 2);
        valores.put("caballo", 3);
        valores.put("rey", 4);
        ArrayList<Carta> mano = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int indice = (int)(Math.random()*cartas.size());
            mano.add(cartas.get(indice));
            cartas.remove(indice);
        }
        int puntos = 0;
        System.out.println("=====================");
        System.out.println("      LA BRISCA");
        System.out.println("=====================");
        for (Carta c : mano) {
            puntos+=valores.getOrDefault(c.getCarta(), 0);
            System.out.println(c);
        }
        System.out.println("=====================");
        System.out.printf("Tienes %d puntos.%n", puntos);
        System.out.println("=====================");
    }
}
