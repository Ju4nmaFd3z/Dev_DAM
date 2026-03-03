package tema_09.ejercicio_PT1_12.Library;

import tema_09.ejercicio_PT1_12.Library.Interfaces.Loanable;

public class Book extends Publication implements Loanable{
    private boolean borrowed;

    public Book(String isbn, String title, int publicationYear){
        super(isbn, title, publicationYear);
        borrowed = false;
    }

    @Override
    public void lend() {
        if (borrowed == false)
            borrowed = true;
        else
            System.out.println("Este libro ya ha sido prestado!");
    }

    @Override
    public void returns() {
        if (borrowed == true)
            borrowed = false;
        else
            System.out.println("Este libro no se puede devolver, no se ha prestado todavía!");
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    @Override
    public String toString(){
        String estado = borrowed ? "(Prestado)" : "(No prestado)";
        return super.toString() + " " + estado;
    }
}
