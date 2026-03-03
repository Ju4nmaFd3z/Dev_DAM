package tema_07;

public class ejercicio_07_PT2_03 {
    public static void main(String[] args) {
        final int FILAS = 4;
        final int COLUMNAS = 5;
        int[][] tabla = new int[FILAS][COLUMNAS];
        int sumaI = 0;
        int sumaJ = 0;
        int total = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tabla[i][j] = (int)(Math.random()*(999-100+1))+100;
                System.out.printf("%7d   ", tabla[i][j]);
                sumaI += tabla[i][j];
            }
            System.out.printf("|%7d%n", sumaI);
            sumaI=0;
        }
        for (int i = 0; i <= COLUMNAS; i++) {
            System.out.print("----------");
        }
        System.out.println();
        for (int i = 0; i < COLUMNAS; i++) {
            for (int j = 0; j < FILAS; j++) {
                sumaJ += tabla[j][i];
            }
            System.out.printf("%7d   ", sumaJ);
            total += sumaJ;
            sumaJ=0;
        }
        System.out.printf("|%7d%n", total);
    }
}
