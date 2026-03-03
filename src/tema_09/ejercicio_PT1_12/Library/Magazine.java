package tema_09.ejercicio_PT1_12.Library;

public class Magazine extends Publication{
    private int number;

    public Magazine(String isbn, String title, int publicationYear, int number){
        super(isbn, title, publicationYear);
        this.number = number;
    }

    public int getNumber(){
        return number;
    }

    @Override
    public String toString(){
        return super.toString();
    }
}
