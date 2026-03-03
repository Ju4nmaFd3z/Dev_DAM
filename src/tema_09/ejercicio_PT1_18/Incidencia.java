package tema_09.ejercicio_PT1_18;

public class Incidencia {
    private static int contadorCodigos = 1;
    private int codigoIncidencia;
    private String estadoIncidencia;
    private int numPuesto;
    private String descIncidencia;
    private String solucionIncidencia;
    private static int pendientes = 0;
    private static int resueltas = 0;

    public Incidencia(int numPuesto, String descIncidencia){
        this.codigoIncidencia = contadorCodigos++;
        this.estadoIncidencia = "Pendiente";
        pendientes++;
        this.numPuesto = numPuesto;
        this.descIncidencia = descIncidencia;
        this.solucionIncidencia = "";
    }

    public void resuelve(String solucionIncidencia){
        if (this.estadoIncidencia.equals("Pendiente")) {
            this.solucionIncidencia = solucionIncidencia;
            this.estadoIncidencia = "Resuelta";
            pendientes--;
            resueltas++;
        }
    }

    public int getCodigoIncidencia() {
        return codigoIncidencia;
    }

    public int getNumPuesto() {
        return numPuesto;
    }

    public String getDescIncidencia() {
        return descIncidencia;
    }

    public String getEstadoIncidencia() {
        return estadoIncidencia;
    }

    public static int getPendientes(){
        return pendientes;
    }

    public static int getResueltas(){
        return resueltas;
    }

    @Override
    public String toString() {
        String resultado = "Incidencia "+getCodigoIncidencia()+" - Puesto: "+getNumPuesto()+" - "+getDescIncidencia()+" - "+getEstadoIncidencia();
        if (estadoIncidencia.equals("Resuelta")) {
            resultado += " - " + solucionIncidencia;
        }
        return resultado;
    }
}