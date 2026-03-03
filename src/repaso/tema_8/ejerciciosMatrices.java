package repaso.tema_8;
import repaso.tema_8.funciones.funciones;

public class ejerciciosMatrices {
    public static void main(String[] args) {
        int[][] array = new int[5][5];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                array[i][j] = (int)(Math.random()*100);
            }
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.printf("%2d ", array[i][j]);
            }
            System.out.println();
        }
        System.out.println("--------------------");
        System.out.println("NOSE:");
        funciones.diagonal(array, 3, 1, "nose");
        System.out.println();
        System.out.println("NESO:");
        funciones.diagonal(array, 4, 4, "neso");
    }
}
