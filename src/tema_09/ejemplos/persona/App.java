package tema_09.ejemplos.persona;

public class App {
    public static void main(String[] args) {

        //Creamos la persona
        Persona persona1 = new Persona("Juanma", "Fernández", "Rodríguez",  18);

        //Llamamos a los métodos
        persona1.saludar();

        //Modificamos algunos datos con los setters
        persona1.setEdad(20);

        //Mostramos los nuevos datos
        System.out.printf("Edad actualizada: %d%n", persona1.getEdad());

        //Mostramos el usuario usando el ToString
        System.out.println("\nInformación del usuario:");
        System.out.println("------------------------");
        System.out.println(persona1);

    }
}
