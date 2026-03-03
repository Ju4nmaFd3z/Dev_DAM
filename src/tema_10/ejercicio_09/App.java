package tema_10.ejercicio_09;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Carta> baraja = new ArrayList<>();
        for (String palo : Carta.palos) {
            for (String carta : Carta.cartas) {
                baraja.add(new Carta(carta, palo));
            }
        }
        ArrayList<Carta> mano = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            int aleatoria = (int) (Math.random() * baraja.size());
            mano.add(baraja.get(aleatoria));
            baraja.remove(aleatoria);
        }
        System.out.println("====================");
        System.out.println("10 cartas aleatorias");
        System.out.println("====================");
        mano.sort(null);
        for (Carta c : mano) {
            System.out.println(c);
        }
        System.out.println("====================");
    }
}