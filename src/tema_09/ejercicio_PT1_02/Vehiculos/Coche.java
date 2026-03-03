package tema_09.ejercicio_PT1_02.Vehiculos;

public class Coche extends Vehiculo{
    
    public Coche(){
        super();
    }

    public void quemaRueda(){
        System.out.println("\nEstoy quemando rueda!");
    }

    @Override
    public void recorre(int kms){
        super.recorre(kms);
        kilometrosRecorridos+=kms;
        System.out.printf("\nEl coche ha recorrido %d kilómetros.%n", kms);
    }
}