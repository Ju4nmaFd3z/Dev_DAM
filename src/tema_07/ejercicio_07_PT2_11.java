package tema_07;

public class ejercicio_07_PT2_11 {
    public static void main(String[] args) {
        final int FILAS = 9;
        final int COLUMNAS = 9;
        final int MINIMO = 200;
        final int MAXIMO = 300;
        int[][] array = new int[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                array[i][j] = (int)(Math.random()*(MAXIMO-MINIMO+1)+MINIMO);
            }
        }
        System.out.println("ARRAY:");
        System.out.println("-----------------------------------");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("\nDiagonal desde la esquina sup. izquierda a la esquina inf. derecha:");
        int maxDiag = Integer.MIN_VALUE;
        int minDiag = Integer.MAX_VALUE;
        int suma = 0;
        for (int i = 0; i < FILAS; i++) {
            int numDiag = array[i][i];
            System.out.print(numDiag+" ");
            maxDiag = Math.max(maxDiag, numDiag);
            minDiag = Math.min(minDiag, numDiag);
            suma+=numDiag;
        }
        double medDiag = (double)suma/FILAS;
        System.out.printf("%nMáximo: %d - Mínimo: %d - Media: %.1f%n", maxDiag, minDiag, medDiag);
    }
}
