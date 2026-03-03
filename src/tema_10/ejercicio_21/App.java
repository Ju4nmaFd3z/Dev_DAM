package tema_10.ejercicio_21;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, String> habitat = new HashMap<>();
        habitat.put("rana", "En los trópicos y cerca de las zonas húmedas y acuáticas.");
        habitat.put("salamandra", "Ecosistemas húmedos.");
        habitat.put("sapo", "En cualquier sitio salvo el desierto y la Antártida.");
        habitat.put("tritón", "América y África.");
        HashMap<String, String> alimentacion = new HashMap<>();
        alimentacion.put("rana", "Larvas e insectos.");
        alimentacion.put("salamandra", "Pequeños crustáceos e insectos.");
        alimentacion.put("sapo", "Insectos, lombrices y pequeños roedores.");
        alimentacion.put("tritón", "Insectos.");
        System.out.println("=== Diccionario de: Anfibios ===");
        System.out.println("   Escribe `SALIR` para salir");
        System.out.println("================================");
        while (true) {
            String entrada = System.console().readLine("Introduzca el tipo de anfibio: ").toLowerCase();
            if (entrada.isEmpty()) continue;
            String entradaFormateada = entrada.substring(0, 1).toUpperCase() + entrada.substring(1);
            if (habitat.containsKey(entrada)) {
                System.out.println("""
                        %n%s
                        ======================================================================
                        Hábitat: %s
                        ----------------------------------------------------------------------
                        Alimentación: %s
                        """.formatted(entradaFormateada, habitat.get(entrada), alimentacion.get(entrada)));
            } else if (entrada.equals("salir")) {
                break;
            } else {
                System.out.println("No existe ese tipo de anfibio.");
            }
        }
        System.out.println("Hasta pronto!");
    }
}
