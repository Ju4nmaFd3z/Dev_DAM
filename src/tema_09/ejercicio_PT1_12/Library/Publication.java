package tema_09.ejercicio_PT1_12.Library;

public class Publication {
    private String isbn;
    private String title;
    private int publicationYear;

    public Publication(String isbn, String title, int publicationYear){
        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;
    }

    public String getIsbn(){
        return isbn;
    }

    public String getTitle(){
        return title;
    }

    public int getPublicationYear(){
        return publicationYear;
    }

    @Override
    public String toString(){
        return "ISBN: " + isbn + ", título: " + title + ", año de publicación: " + publicationYear;
    }
}
