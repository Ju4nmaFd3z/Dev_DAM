package tema_10.ejercicio_01;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<String> alumnos = new ArrayList<>();
        alumnos.add("Juanma Fernández");
        alumnos.add("Curro Portillo");
        alumnos.add("Víctor Pagola");
        alumnos.add("Juan Rolando");
        alumnos.add("Jazmín Gutiérrez");
        alumnos.add("Marco Álvarez");
        for (String a : alumnos) {
            System.out.println(a);
        }
    }
}