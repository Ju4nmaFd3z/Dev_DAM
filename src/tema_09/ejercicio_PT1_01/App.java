package tema_09.ejercicio_PT1_01;

public class App {
    public static void main(String[] args) {
        Caballo caballo1 = new Caballo("Trueno");
        Caballo caballo2 = new Caballo("Fandango");

        caballo1.presentarse();
        caballo1.trotar();
        caballo1.relinchar();
        caballo1.comer();
        caballo2.presentarse();
        caballo2.trotar();
        caballo2.relinchar();
        caballo2.comer();
    }
}
