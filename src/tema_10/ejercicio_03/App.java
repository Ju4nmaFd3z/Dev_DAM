package tema_10.ejercicio_03;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        try {
            for (int i = 0; i < 10; i++) {
                int numero = Integer.parseInt(System.console().readLine("Introduzca un número entero: "));
                numeros.add(numero);
            }
            numeros.sort(null);
            System.out.println("ArrayList Ordenado:");
            for (Integer integer : numeros) {
                System.out.println(integer);
            }
        } catch (NumberFormatException e) {
            System.out.println("Ha introducido un valor incorrecto.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}