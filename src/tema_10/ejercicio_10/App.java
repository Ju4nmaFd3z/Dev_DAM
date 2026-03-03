package tema_10.ejercicio_10;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("casa", "house");
        diccionario.put("coche", "car");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("tierra", "earth");
        diccionario.put("cielo", "sky");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("árbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("pan", "bread");
        diccionario.put("leche", "milk");
        diccionario.put("puerta", "door");
        diccionario.put("ventana", "window");
        diccionario.put("tiempo", "time");

        System.out.println("=== MINI DICCIONARIO  Español - Inglés ===");
        System.out.println(" [Teclee `Salir del programa` para salir]");
        System.out.println("==========================================");
        String entrada;
        boolean salir = false;

        do {
            entrada = System.console().readLine("Introduzca la palabra a traducir: ").toLowerCase();
            if (diccionario.containsKey(entrada)) {
                System.out.printf("La traducción de %s al inglés es: %s%n", entrada, diccionario.get(entrada));
            } else if (entrada.equals("salir del programa")) {
                salir = true;
            } else
                System.out.println("No se ha encontrado ninguna traducción.");
        } while (!salir);
        System.out.println("Hasta pronto!");
    }
}
