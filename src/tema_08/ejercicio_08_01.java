package tema_08;
import tema_08.funciones.funciones;

public class ejercicio_08_01 {
    public static void main(String[] args) {
        try {
            int num = Integer.parseInt(System.console().readLine("Introduzca un número: "));
            System.out.printf("El número %d %ses capicúa.%n", num, (funciones.esCapicua(num))?"":"no ");
        } catch (NumberFormatException e) {
            System.out.println("Ha introducido un valor incorrecto.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}