package tema_10.repaso.ejercicio_02;

public class Libro implements Identificable<String>{
    private final String isbn;
    private final String titulo;

    public Libro (String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String obtenerID() {
        return isbn;
    }
}
