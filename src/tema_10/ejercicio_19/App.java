package tema_10.ejercicio_19;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("caliente", "hot");
        diccionario.put("ardiente", "hot");
        diccionario.put("abrasador", "hot");
        diccionario.put("rojo", "red");
        diccionario.put("verde", "green");
        diccionario.put("agujetas", "stiff");
        diccionario.put("hierro", "iron");
        diccionario.put("grande", "big");
        System.out.println("=== Diccionario de sinónimos ===");
        System.out.println("   Escribe `salir` para salir");
        System.out.println("================================");
        do {
            String entrada = System.console().readLine("Introduzca una palabra y le daré los sinónimos: ").toLowerCase();
            if (entrada.isEmpty())
                continue;
            if (entrada.equals("salir"))
                break;
            if (!diccionario.containsKey(entrada)) {
                System.out.println("No conozco esa palabra.");
            } else {
                String valorIngles = diccionario.get(entrada);
                boolean tieneSinonimos = false;
                String sinonimos = "";
                for (String clave : diccionario.keySet()) {
                    if (diccionario.get(clave).equals(valorIngles) && !clave.equals(entrada)) {
                        if (!sinonimos.isEmpty()) sinonimos += ", ";
                        sinonimos += clave;
                        tieneSinonimos = true;
                    }
                }
                if (tieneSinonimos)
                    System.out.printf("Sinónimos de %s: %s%n", entrada, sinonimos);
                else
                    System.out.println("No conozco sinónimos de esa palabra.");
            }
        } while (true);
        System.out.println("Hasta pronto!");
    }
}