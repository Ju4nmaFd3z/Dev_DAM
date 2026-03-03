package tema_07;

public class ejercicio_07_PT2_04 {
    public static void main(String[] args) throws Exception {
        final int FILAS = 4;
        final int COLUMNAS = 5;
        int[][] tabla = new int[FILAS][COLUMNAS];
        int sumaI = 0;
        int sumaJ = 0;
        int total = 0;
        System.out.print("\nCalculando");
        for (int i = 0; i < 3; i++) {
            Thread.sleep(300);
            System.out.print(".");
        }
        Thread.sleep(300);
        System.out.print("\r             \r");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tabla[i][j] = (int)(Math.random()*(999-100+1))+100;
                Thread.sleep(150);
                System.out.printf("%7d   ", tabla[i][j]);
                sumaI += tabla[i][j];
            }
            Thread.sleep(300);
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
            Thread.sleep(300);
            System.out.printf("%7d   ", sumaJ);
            total += sumaJ;
            sumaJ=0;
        }
        Thread.sleep(450);
        System.out.printf("|%7d%n", total);
        System.out.println();
    }
}
