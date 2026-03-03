package tema_10.repaso.ejercicio_02;

public class Pelicula implements Identificable<String>{
    private final String codigoAlfabetico;
    private final String director;

    public Pelicula (String codigoAlfabetico, String director) {
        this.codigoAlfabetico = codigoAlfabetico;
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    @Override
    public String obtenerID() {
        return codigoAlfabetico;
    }
}
