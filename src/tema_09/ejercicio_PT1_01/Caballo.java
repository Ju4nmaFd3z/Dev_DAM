package tema_09.ejercicio_PT1_01;

public class Caballo {
    private String nombre;
    
    public Caballo(String nombre){
        this.nombre = nombre;
    }
    
    public void presentarse(){
        System.out.println("Hola, me llamo "+this.nombre);
    }

    public void trotar(){
        System.out.println("Tocotoc, Tocotoc, Tocotoc...");
    }

    public void relinchar(){
        System.out.println("Hiiiiiiieeeeee");
    }

    public void comer(){
        System.out.println("Ñam, Ñam, Ñam...");
    }
}
