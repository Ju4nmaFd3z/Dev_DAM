package tema_09.ejercicio_PT1_02.Vehiculos;

public class Bicicleta extends Vehiculo{
    
    public Bicicleta(){
        super();
    }

    public void caballito(){
        System.out.println("\nEstoy haciendo el caballito!");
    }

    @Override
    public void recorre(int kms){
        super.recorre(kms);
        kilometrosRecorridos+=kms;
        System.out.printf("\nLa bicicleta ha recorrido %d kilómetros.%n", kms);
    }
}
