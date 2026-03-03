package tema_10.ejercicio_20;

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
                boolean respuestaCorrecta = false;
                do {
                    String respuestaNuevaPalabra = System.console().readLine("No conozco esa palabra ¿Quiere añadirla al diccionario? (s/n): ").toLowerCase();
                    switch (respuestaNuevaPalabra) {
                        case "s":
                            String nuevaPalabraEnIngles = System.console().readLine("Introduzca la traducción de %s en inglés: ", entrada).toLowerCase();
                            diccionario.put(entrada, nuevaPalabraEnIngles);
                            System.out.println("Gracias por enseñarme nuevas palabras.");
                            respuestaCorrecta = true;
                            break;
                        case "n":
                            System.out.println("De acuerdo.");
                            respuestaCorrecta = true;
                            break;
                        default:
                            System.out.println("Debe introducir una opción válida (s/n).");
                            break;
                    }
                } while (!respuestaCorrecta);
            } else {
                String valorIngles = diccionario.get(entrada);
                boolean tieneSinonimos = false;
                String sinonimos = "";
                for (String clave : diccionario.keySet()) {
                    if (diccionario.get(clave).equals(valorIngles) && !clave.equals(entrada)) {
                        if (!sinonimos.isEmpty())
                            sinonimos += ", ";
                        sinonimos += clave;
                        tieneSinonimos = true;
                    }
                }
                if (tieneSinonimos)
                    System.out.printf("Sinónimos de %s: %s%n", entrada, sinonimos);
                else {
                    boolean respuestaCorrecta = false;
                    do {
                        String respuestaNuevoSinonimo = System.console().readLine("No conozco sinónimos de esa palabra ¿Quiere añadir alguno? (s/n): ").toLowerCase();
                        switch (respuestaNuevoSinonimo) {
                            case "s":
                                String nuevoSinonimo = System.console().readLine("Introduzca un sinónimo de %s: ", entrada).toLowerCase();
                                diccionario.put(nuevoSinonimo, valorIngles);
                                System.out.println("Gracias por enseñarme nuevos sinónimos.");
                                respuestaCorrecta = true;
                                break;
                            case "n":
                                System.out.println("De acuerdo.");
                                respuestaCorrecta = true;
                                break;
                            default:
                                System.out.println("Debe introducir una opción válida (s/n).");
                                break;
                        }
                    } while (!respuestaCorrecta);
                }
            }
        } while (true);
        System.out.println("Hasta pronto!");
    }
}