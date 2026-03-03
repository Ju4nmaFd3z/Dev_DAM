package tema_08;
import tema_08.funciones.funciones;

public class ejercicio_08_15 {
    public static void main(String[] args) {
        for (int i=1; i<=1000; i++){
            if (funciones.esPrimo(i)) System.out.print(i+" ");
        }
    }
}