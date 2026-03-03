package tema_10.ejercicio_11;

import java.util.ArrayList;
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
        System.out.println("=== TEST PALABRAS Español - Inglés ===");
        System.out.println("======================================");
        int porAcertar = 5;
        int acertadas = 0;
        ArrayList<String> keys = new ArrayList<>(diccionario.keySet());
        for (int i = 0; i < porAcertar; i++) {
            int aleatoria = (int)(Math.random()*keys.size());
            String palabraAleatoria = keys.get(aleatoria);
            keys.remove(aleatoria);
            String entrada = System.console().readLine("En inglés, " + palabraAleatoria + " es: ").toLowerCase();
            if (diccionario.get(palabraAleatoria).equals(entrada)) {
                acertadas++;
            }
        }
        System.out.printf("Has acertado %d palabras y has fallado %d! %s%n", acertadas, porAcertar-acertadas, (porAcertar-acertadas==0)?"Buen trabajo!":"Inténtalo de nuevo...");
    }
}
