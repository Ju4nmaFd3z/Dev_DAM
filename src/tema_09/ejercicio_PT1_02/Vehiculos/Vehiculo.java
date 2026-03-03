package tema_09.ejercicio_PT1_02.Vehiculos;

public abstract class Vehiculo implements Movimiento{
    private static int vehiculosCreados;
    private static int kilometrosTotales;
    protected int kilometrosRecorridos;

    public Vehiculo(){
        vehiculosCreados++;
    }

    public static int getVehiculosCreados(){
        return vehiculosCreados;
    }

    public static int getKilometrosTotales(){
        return kilometrosTotales;
    }

    public int getKilometrosRecorridos(){
        return kilometrosRecorridos;
    }

    private static void sumaKilometros (int kms){
        kilometrosTotales+=kms;
    }

    @Override
    public void recorre(int kms){
        sumaKilometros(kms);
    }
}
