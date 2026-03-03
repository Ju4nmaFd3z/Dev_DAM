package tema_10.ejercicio_07;

import java.util.ArrayList;

public class App {
    static String[] values = { "1 Céntimo", "2 Céntimos", "5 Céntimos", "10 Céntimos", "20 Céntimos", "50 Céntimos", "1 Euro", "2 Euros" };
    static String[] positions = { "Cara", "Cruz" };

    public static void main(String[] args) {
        ArrayList<Coin> coins = new ArrayList<>();
        System.out.println("---EUROCOIN MACHINE---");
        // Generar primera moneda
        Coin firstCoin = generateCoin();
        coins.add(firstCoin);
        // Generar el resto validando primero
        do {
            Coin newCoin = generateCoin();
            if (validateCoins(coins.getLast(), newCoin)) {
                coins.add(newCoin);
            }
        } while (coins.size() < 6);
        // Imprimir monedas
        for (Coin coin : coins) {
            System.out.println(coin);
        }
    }

    public static Coin generateCoin() {
        String value = values[(int) (Math.random() * values.length)];
        String position = positions[(int) (Math.random() * positions.length)];
        return new Coin(value, position);
    }

    public static boolean validateCoins(Coin coin1, Coin coin2) {
        return (coin1.getValue().equals(coin2.getValue()) || coin1.getPosition().equals(coin2.getPosition()));
    }
}
