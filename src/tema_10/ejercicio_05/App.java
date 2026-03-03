package tema_10.ejercicio_05;
import java.util.ArrayList;

public class App {
    public static void pintarMenu() {
        System.out.println("\nCOLECCIÓN DE DISCOS");
        System.out.println("===================");
        System.out.println("1. Listado");
        System.out.println("2. Nuevo Disco");
        System.out.println("3. Modificar");
        System.out.println("4. Borrar");
        System.out.println("5. Salir");
    }
    public static int pedirOpcionValida() {
        int opcion = 0;
        boolean valida = false;
        do {
            try {
                opcion = Integer.parseInt(System.console().readLine("Introduzca una opción: "));
            } catch (NumberFormatException e) {
                System.out.println("Ha introducido un valor incorrecto.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
            if (opcion >= 1 && opcion <= 5) {
                valida = true;
            } else {
                System.out.println("Introduce una opción entre 1 y 5.");
            }
        } while (!valida);
        return opcion;
    }
    public static Disco buscarPorCodigo(ArrayList<Disco> discos, String codigo) {
        for (Disco disco : discos) {
            if (disco.getCodigo().equalsIgnoreCase(codigo)) {
                return disco;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        ArrayList<Disco> discos = new ArrayList<>();
        discos.add(new Disco("GASA41", "Wim Mertens", "Maximazing the Audience", "Instrumental", 50));
        discos.add(new Disco("FGHQ64", "Metallica", "Black Album", "Hard Rock", 46));
        discos.add(new Disco("TYUI89", "Supersubmarina", "Viento de Cara", "Pop Rock", 42));
        int opcion;
        do {
            pintarMenu();
            opcion = pedirOpcionValida();
            switch (opcion) {
                case 1:
                    System.out.println("\nLISTADO");
                    System.out.println("=======");
                    if (discos.isEmpty()) {
                        System.out.println("No hay discos en la colección.");
                    } else {
                        for (Disco disco : discos) {
                            System.out.println(disco);
                        }
                    }
                    break;
                case 2:
                    System.out.println("\nNUEVO DISCO");
                    System.out.println("===========");
                    String codigo = System.console().readLine("Código: ");
                    String autor = System.console().readLine("Autor: ");
                    String titulo = System.console().readLine("Título: ");
                    String genero = System.console().readLine("Género: ");
                    int duracion = 0;
                    try {
                        duracion = Integer.parseInt(System.console().readLine("Duración: "));
                    } catch (NumberFormatException e) {
                        System.out.println("Duración no válida, se asignará 0.");
                    }
                    discos.add(new Disco(codigo, autor, titulo, genero, duracion));
                    System.out.println("Disco añadido correctamente.");
                    break;
                case 3:
                    System.out.println("\nMODIFICAR");
                    System.out.println("=========");
                    String codigoModificar = System.console().readLine("Introduce el código del disco a modificar: ");
                    Disco discoModificar = buscarPorCodigo(discos, codigoModificar);
                    if (discoModificar == null) {
                        System.out.println("No se encontró ningún disco con ese código.");
                    } else {
                        System.out.println("Disco encontrado. Pulse INTRO para dejar el valor sin cambios.");
                        String nuevoAutor = System.console().readLine("Autor (" + discoModificar.getAutor() + "): ");
                        if (!nuevoAutor.isBlank()) discoModificar.setAutor(nuevoAutor);
                        String nuevoTitulo = System.console().readLine("Título (" + discoModificar.getTitulo() + "): ");
                        if (!nuevoTitulo.isBlank()) discoModificar.setTitulo(nuevoTitulo);
                        String nuevoGenero = System.console().readLine("Género (" + discoModificar.getGenero() + "): ");
                        if (!nuevoGenero.isBlank()) discoModificar.setGenero(nuevoGenero);
                        String nuevaDuracion = System.console().readLine("Duración (" + discoModificar.getDuracion() + "): ");
                        if (!nuevaDuracion.isBlank()) {
                            try {
                                discoModificar.setDuracion(Integer.parseInt(nuevaDuracion));
                            } catch (NumberFormatException e) {
                                System.out.println("Duración no válida, se mantiene la anterior.");
                            }
                        }
                        System.out.println("Disco modificado correctamente.");
                    }
                    break;
                case 4:
                    System.out.println("\nBORRAR");
                    System.out.println("======");
                    String codigoBorrar = System.console().readLine("Introduce el código del disco a borrar: ");
                    Disco discoBorrar = buscarPorCodigo(discos, codigoBorrar);
                    if (discoBorrar == null) {
                        System.out.println("No se encontró ningún disco con ese código.");
                    } else {
                        discos.remove(discoBorrar);
                        System.out.println("Disco eliminado correctamente.");
                    }
                    break;
                case 5:
                    System.out.println("Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 5);
    }
}