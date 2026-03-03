package tema_09.ejercicio_PT1_02;

import tema_09.ejercicio_PT1_02.Vehiculos.Bicicleta;
import tema_09.ejercicio_PT1_02.Vehiculos.Coche;
import tema_09.ejercicio_PT1_02.Vehiculos.Vehiculo;

public class App {
    public static void main(String[] args) {
        Coche coche = new Coche();
        Bicicleta bicicleta = new Bicicleta();

        try {
            boolean salir = false;
            int kms;
            do {
                pintaMenu();
                int opcion = Integer.parseInt(System.console().readLine());
                switch (opcion) {
                    case 1:
                        kms = Integer.parseInt(System.console().readLine("¿Cuántos kilómetros quiere recorrer?: "));
                        bicicleta.recorre(kms);
                        break;
                    case 2:
                        bicicleta.caballito();
                        break;
                    case 3:
                        kms = Integer.parseInt(System.console().readLine("¿Cuántos kilómetros quiere recorrer?"));
                        coche.recorre(kms);
                        break;
                    case 4:
                        coche.quemaRueda();
                        break;
                    case 5:
                        Bicicleta.getKilometrosTotales();
                        break;
                    case 6:
                        Coche.getKilometrosTotales();
                        break;
                    case 7:
                        Vehiculo.getKilometrosTotales();
                        break;
                    case 8:
                        System.out.println("\nHasta pronto!");
                        salir = true;
                        break;
                    default:
                        System.out.println("\nDebe introducir una opción correcta (1-8)");
                        break;
                }
            } while (!salir);
        } catch (NumberFormatException e) {
            System.out.println("\nHa introducido un valor incorrecto.");
        } catch (Exception e) {
            System.out.println("\nHa ocurrido un error inesperado.");
        }
    }

    private static void pintaMenu(){
        System.out.print("""
                \n1. Anda con la bicicleta
                2. Haz el caballito con la bicicleta
                3. Anda con el coche
                4. Quema rueda con el coche
                5. Ver kilometraje de la bicicleta
                6. Ver kilometraje del coche
                7. Ver kilometraje total
                8. Salir
                ------------------------------------
                Elige una opción (1-8):
                """);
    }
}
