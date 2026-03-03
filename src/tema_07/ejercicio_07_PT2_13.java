package tema_07;

public class ejercicio_07_PT2_13 {
    public static void main(String[] args) {
        final int COLUMNAS = 10;
        final int MINIMO_ESTATURA = 140;
        final int MAXIMO_ESTATURA = 210;
        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        int paises = pais.length;
        int[][] estaturas = new int[paises][COLUMNAS];
        for (int i = 0; i < paises; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                estaturas[i][j] = (int)(Math.random()*(MAXIMO_ESTATURA-MINIMO_ESTATURA+1)+MINIMO_ESTATURA);
            }
        }
        int espacios1Fila = 10+(4*COLUMNAS)+3;
        System.out.printf("%"+espacios1Fila+"c%4s%4s%4s%n", ' ', "MED", "MIN", "MAX");
        for (int i = 0; i < paises; i++) {
            System.out.printf("%10s:", pais[i]);
            int sumaPais = 0;
            int minPais = Integer.MAX_VALUE;
            int maxPais = Integer.MIN_VALUE;
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf("%4d", estaturas[i][j]);
                sumaPais+=estaturas[i][j];
                minPais = Math.min(minPais, estaturas[i][j]);
                maxPais = Math.max(maxPais, estaturas[i][j]);
            }
            double medPais = (double)sumaPais/COLUMNAS;
            System.out.printf(" |%4.0f%4d%4d%n", medPais, minPais, maxPais);
        }
    }
}
