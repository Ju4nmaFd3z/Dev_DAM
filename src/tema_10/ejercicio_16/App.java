package tema_10.ejercicio_16;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, String> capitales = new HashMap<>();
        capitales.put("España", "Madrid");
        capitales.put("Portugal", "Lisboa");
        capitales.put("Francia", "París");
        System.out.println("======================================");
        System.out.println("       DICCIONARIO DE CAPITALES       ");
        System.out.println("     Introduce `SALIR` para salir     ");
        System.out.println("======================================");
        String entrada;
        do {
            entrada = System.console().readLine("Escribe el nombre de un país y te diré su capital: ");
            if (entrada.equalsIgnoreCase("salir")) break;
            if (entrada.isBlank()) {
                System.out.println("Debe introducir un país.");
                continue;
            }
            entrada = entrada.substring(0, 1).toUpperCase() + entrada.substring(1);
            if (capitales.containsKey(entrada)) {
                System.out.printf("La capital de %s es %s.%n", entrada, capitales.get(entrada));
            } else {
                String nuevaCapital = System.console().readLine("No conozco la respuesta. ¿Cuál es la capital de %s?%n", entrada);
                if (nuevaCapital.isBlank()) {
                    System.out.println("Debe introducir una capital.");
                    continue;
                }
                nuevaCapital = nuevaCapital.substring(0, 1).toUpperCase() + nuevaCapital.substring(1);
                capitales.put(entrada, nuevaCapital);
                System.out.println("Gracias por enseñarme nuevas capitales!");
            }
        } while (true);
        System.out.println("Hasta pronto!");
    }
}
