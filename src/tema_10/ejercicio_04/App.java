package tema_10.ejercicio_04;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<String> palabras = new ArrayList<>();
        try {
            for (int i = 0; i < 10; i++) {
                String palabra = System.console().readLine("Introduzca una palabra: ");
                if (palabra == null || palabra.isEmpty()) {
                    System.out.println("No ha introducido una palabra válida.");
                    i--;
                } else {
                    palabras.add(palabra);
                }
            }
            palabras.sort(null);
            System.out.println("ArrayList ordenado:");
            for (String palabra : palabras) {
                System.out.println(palabra);
            }
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}
