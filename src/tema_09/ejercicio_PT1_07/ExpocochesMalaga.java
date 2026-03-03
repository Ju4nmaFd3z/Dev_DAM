package tema_09.ejercicio_PT1_07;

public class ExpocochesMalaga {
    public static void main(String[] args) {
        try {
            System.out.println("EXPOCOCHES MÁLAGA");
            System.out.println("-----------------");
            System.out.println("1. Mostrar número de entradas libres");
            System.out.println("2. Vender entradas");
            System.out.println("3. Salir");
            int opcion = Integer.parseInt(System.console().readLine("Elige una opción: "));
            boolean salir = false;
            do {
                switch (opcion) {
                    case 1:
                        System.out.printf("En la zona Principal hay %d.%n");
                        System.out.printf("En la zona de Compra-Venta hay %d.%n");
                        System.out.printf("En la zona VIP hay %d.%n");
                        break;
                    case 2:
                        System.out.println("1. Principal");
                        System.out.println("2. Compra-Venta");
                        System.out.println("3. VIP");
                        int zona = Integer.parseInt(System.console().readLine("Elige la zona para la que quieres comprar las entradas: "));
                        //TODO: DoWhile validando respuesta
                        int numEntradas = Integer.parseInt(System.console().readLine("¿Cuántas entradas quieres? "));
                        //TODO: DoWhile validando que quepan USANDO FUNCIONES
                        break;
                    case 3:
                        System.out.println("Hasta pronto!");
                        salir = true;
                        break;
                    default:
                        System.out.println("Debe introducir una opción válida!");
                        break;
                }
            } while (!salir);
        } catch (NumberFormatException e) {
            System.out.println("Ha introducido un valor incorrecto.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}
