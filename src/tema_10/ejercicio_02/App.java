package tema_10.ejercicio_02;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        int tamaño = (int)(Math.random()*(20-10+1))+10;
        ArrayList<Double> valores = new ArrayList<>();
        for (int i = 0; i < tamaño; i++) {
            double numero = Math.random() * 101;
            valores.add(numero);
        }
        double suma = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;
        for (double num : valores) {
            suma += num;
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }
        double media = suma / tamaño;
        System.out.printf("Suma: %.2f%n", suma);
        System.out.printf("Media: %.2f%n", media);
        System.out.printf("Máximo: %.2f%n", max);
        System.out.printf("Mínimo: %.2f%n", min);
    }
}