package repaso.tema_8.funciones;

public class funciones {
    public static int[][] generaArrayBiInt(int largo, int ancho, int minimo, int maximo){
        int[][] array = new int[largo][ancho];
        for (int i = 0; i < largo; i++) {
            for (int j = 0; j < ancho; j++) {
                array[i][j]=(int)(Math.random()*((maximo-minimo)+1)+minimo);
            }
        }
        return array;
    }
    public static void filaDeArrayBiInt(int[][] array, int fila){
        System.out.printf("Fila %d:", fila);
        for (int j = 0; j < array[0].length; j++) {
            System.out.print(array[fila][j]+" ");
        }
    }

    public static void columnaDeArrayBiInt(int[][] array, int columna){
        System.out.printf("Columna %d:", columna);
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i][columna]+" ");
        }
    }
    public static void coordenadasEnArrayBiInt(int[][] array, int num){
        System.out.printf("Coordenadas del %d (Fila, Columna):", num);
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                if (array[i][j]==num) {
                    System.out.print(i+" "+j);
                    break;
                } else System.out.println("-1 -1");
            }
        }
    }
    static public void esPuntoDeSilla(int[][] array, int num){
        System.out.println("Función sin implementar");
    }
    static public void diagonal(int[][] array, int fila, int columna, String direccion){
        int filas = array.length;
        int columnas = array[0].length;
        
        if (direccion.equalsIgnoreCase("nose")) {
            while (fila>0 && columna>0) {
                fila--;
                columna--;
            }
            while (fila<filas && columna<columnas) {
                System.out.print(array[fila][columna]+" ");
                fila++;
                columna++;
            }
        } else if (direccion.equalsIgnoreCase("neso")) {
            while (fila>0 && columna<columnas-1) {
                fila--;
                columna++;
            }
            while (fila<filas && columna>=0) {
                System.out.print(array[fila][columna]+" ");
                fila++;
                columna--;
            }
        } else System.out.println("Dirección Inválida");
    }
}