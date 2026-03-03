package tema_09.ejemplos.persona;

public class Persona {

    //Atributos

    private String nombre;
    private String apellido1;
    private String apellido2;
    private int edad;

    //Constructor

    public Persona (String nombre, String apellido1, String apellido2, int edad){
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.edad = edad;
    }

    //Métodos

    public void saludar() {
        System.out.printf("Hola, me llamo %s %s y tengo %d años.%n", nombre, apellido1, edad);
    }

    public void dormir() {
        System.out.printf("Soy %s y estoy reventado... Me voy a dormir%n", nombre);
    }

    //Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        } else {
            System.out.println("La edad no puede ser negativa");
        }
    }

    @Override
    public String toString() {
        return nombre + " " + apellido1 + " " + apellido2 + " (" + edad + " años)";
    }

}
