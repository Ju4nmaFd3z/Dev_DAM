package tema_08;
import tema_08.funciones.funciones;

public class ejercicio_08_16 {
    public static void main(String[] args) {
        for (int i = 1; i <=9999 ; i++) {
            if (funciones.esCapicua(i)) System.out.print(i+" ");
        }
    }
}