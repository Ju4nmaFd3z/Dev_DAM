package tema_09.ejercicio_PT1_12;

import tema_09.ejercicio_PT1_12.Library.Book;
import tema_09.ejercicio_PT1_12.Library.Magazine;

public class App {
    public static void main(String[] args) {
        Book libro1 = new Book("123456", "La Ruta Prohibida", 2007);
        Book libro2 = new Book("112233", "Los Otros", 2016);
        Book libro3 = new Book("456789", "La rosa del mundo", 1995);
        Magazine revista1 = new Magazine("444555", "Año Cero", 2019, 344);
        Magazine revista2 = new Magazine("002244", "National Geographic", 2003, 255);
        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println(revista1);
        System.out.println(revista2);
        libro2.lend();
        if (libro2.isBorrowed()) {
        System.out.println("Se ha prestado el libro");
        }
        libro2.lend();
        libro2.returns();
        if (libro2.isBorrowed()) {
        System.out.println("Se ha prestado el libro");
        }
        libro3.lend();
        System.out.println(libro2);
        System.out.println(libro3);
    }
}
