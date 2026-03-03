package tema_07;

public class ejercicio_07_PT2_06 {
    public static void main(String[] args) {
        final int FILAS = 6;
        final int COLUMNAS = 11;
        int[][] tabla = new int[FILAS][COLUMNAS];
        int max = Integer.MIN_VALUE;
        int filMax = 0;
        int colMax = 0;
        int min = Integer.MAX_VALUE;
        int filMin = 0;
        int colMin = 0;
        System.out.print("\n   ");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.printf("%6d", i);
        }
        System.out.println();
        System.out.print("    ");
        System.out.print("┌");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.print("──────");
        }
        System.out.print("┐");
        for (int i = 0; i < FILAS; i++) {
            System.out.println();
            System.out.printf("%3d │", i);
            for (int j = 0; j < COLUMNAS; j++) {
                boolean repetido;
                int numNuevo;
                do {
                    repetido = false;
                    numNuevo = (int)(Math.random()*1001);
                    for (int k = 0; k < FILAS; k++) {
                        for (int k2 = 0; k2 < COLUMNAS; k2++) {
                            if (k==i && k2==j) break;
                            if (tabla[k][k2]==numNuevo) {
                                repetido = true;
                                break;
                            }
                        }
                        if (repetido) break;
                    }
                } while (repetido);
                tabla[i][j]=numNuevo;
                System.out.printf("%4d  ", tabla[i][j]);
                if (tabla[i][j]>max) {
                    max = tabla[i][j];
                    filMax = i;
                    colMax = j;
                }
                if (tabla[i][j]<min) {
                    min = tabla[i][j];
                    filMin = i;
                    colMin = j;
                }
            }
            System.out.print("│");
        }
        System.out.println();
        System.out.print("    ");
        System.out.print("└");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.print("──────");
        }
        System.out.println("┘");
        System.out.printf("%nEl máximo es %d y está en la fila %d, columna %d.", max, filMax, colMax);
        System.out.printf("%nEl mínimo es %d y está en la fila %d, columna %d.%n", min, filMin, colMin);
        System.out.println();
    }
}
