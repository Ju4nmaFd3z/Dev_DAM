package tema_10.ejercicio_08;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        String[] cartas = { "as", "2", "3", "4", "5", "6", "7", "sota", "caballo", "rey" };
        String[] palos = { "bastos", "copas", "espadas", "oros" };
        ArrayList<Carta> baraja = new ArrayList<>();
        for (String palo : palos) {
            for (String carta : cartas) {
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
        for (Carta c : mano) {
            System.out.println(c);
        }
        System.out.println("====================");
    }
}