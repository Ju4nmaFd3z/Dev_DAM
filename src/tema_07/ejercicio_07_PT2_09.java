package tema_07;

public class ejercicio_07_PT2_09 {
    public static void main(String[] args) {
        final int FILAS = 8;
        final int COLUMNAS = 8;
        int[][] original = new int[FILAS][COLUMNAS];
        int[][] rotado = new int[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                original[i][j] = (int)(Math.random()*101);
            }
        }
        System.out.println("\nArray Original");
        System.out.println("--------------");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf("%5d", original[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("\nArray Rotado");
        System.out.println("------------");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS/2; j++) {
                System.out.printf("%5d", rotado[i][j]);
            }
            for (int j = COLUMNAS/2; j < COLUMNAS; j++) {
                System.out.printf("%5d", rotado[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
}
//TODO: Implementar lógica matriz y terminar ejercicio