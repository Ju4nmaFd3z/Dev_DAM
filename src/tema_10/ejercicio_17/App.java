package tema_10.ejercicio_17;

public class App {
    public static void main(String[] args) {
        Carrito miCarrito = new Carrito();
        miCarrito.agrega(new Elemento("Tarjeta SD 64Gb", 19.95, 2));
        miCarrito.agrega(new Elemento("Canon EOS 2000D", 449, 1));
        System.out.println(miCarrito);
        System.out.printf("Hay %d productos en la cesta.%n", miCarrito.numeroDeElementos());
        System.out.printf("El total asciende a %.2f euros.%n", miCarrito.importeTotal());
        System.out.println("\nContinúa la compra...\n");
        miCarrito.agrega(new Elemento("Samsung Galaxy Tab", 199, 3));
        miCarrito.agrega(new Elemento("Tarjeta SD 64Gb", 19.95, 1));
        System.out.println(miCarrito);
        System.out.printf("Ahora hay %d productos en la cesta.%n", miCarrito.numeroDeElementos());
        System.out.printf("El total asciende a %.2f euros.%n", miCarrito.importeTotal());
    }
}
