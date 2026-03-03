package tema_08;
import tema_08.funciones.funciones;

public class ejercicio_08_12 {
    public static void main(String[] args) {
        try {
            int num = Integer.parseInt(System.console().readLine("Introduzca un número: "));
            int digito = Integer.parseInt(System.console().readLine("Introduzca un digito: "));
            System.out.printf("Si al %d se le pega por delante el %d da el %d.%n", num, digito, funciones.pegaPorDelante(num, digito));
        } catch (NumberFormatException e) {
            System.out.println("Ha introducido un valor incorrecto.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}