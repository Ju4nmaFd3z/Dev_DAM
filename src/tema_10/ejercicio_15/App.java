package tema_10.ejercicio_15;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        final String DESCUENTO = "ECODTO";
        boolean descuentoActivo = false;
        Double descuento = 0.0;
        HashMap<String, Double> productos = new HashMap<>();
        productos.put("avena", 2.21);
        productos.put("garbanzos", 2.39);
        productos.put("tomates", 1.59);
        productos.put("jengibre", 3.13);
        productos.put("quinoa", 4.50);
        productos.put("guisantes", 1.60);
        HashMap<String, Integer> carrito = new HashMap<>();
        String productoIntroducido = "";
        int cantidadIntroducida = 0;
        System.out.println("==============================================");
        System.out.println("            Supermercados El Zagal");
        System.out.println("==============================================");
        do {
            productoIntroducido = System.console().readLine("Producto: ").toLowerCase();
            if (productoIntroducido.equals("fin")) continue;
            if (!productos.containsKey(productoIntroducido)) {
                System.out.println("Debe introducir un producto válido!");
                continue;
            }
            try {
                cantidadIntroducida = Integer.parseInt(System.console().readLine("Cantidad: "));
            } catch (NumberFormatException e) {
                System.out.println("Debe introducir una cantidad correcta!");
                continue;
            }
            if (carrito.containsKey(productoIntroducido)) {
                carrito.put(productoIntroducido, (carrito.get(productoIntroducido)+cantidadIntroducida));
            } else {
                carrito.put(productoIntroducido, cantidadIntroducida);
            }
        } while (!productoIntroducido.equals("fin"));
        String descuentoIntroducido = System.console().readLine("Introduzca código de descuento (INTRO si no tiene ninguno): ");
        if (descuentoIntroducido.equals(DESCUENTO)) {
            System.out.println("Descuento aplicado correctamente!");
            descuentoActivo = true;
        } else if (descuentoIntroducido.isEmpty()) {
            System.out.println("No se ha introducido ningún descuento.");
        } else {
            System.out.println("Código de descuento inválido!");
        }
        Double total = 0.0;
        System.out.println("=======================================");
        System.out.println("Producto   Precio   Cantidad   Subtotal");
        System.out.println("=======================================");
        for (String string : carrito.keySet()) {
            String producto = string.substring(0,1).toUpperCase() + string.substring(1);
            double precio = productos.get(string);
            int cantidad = carrito.get(string);
            double subtotal = precio*cantidad;
            total += subtotal;
            System.out.printf("%-11s%-9.2f%-11d%-8.2f%n", producto, precio, cantidad, subtotal);
        }
        if (descuentoActivo) {
            descuento = total*0.1;
            System.out.println("=======================================");
            System.out.printf("  Descuento: %.2f%n", descuento);
            System.out.println("=======================================");
        }
        System.out.println("=======================================");
        System.out.println("TOTAL: "+(total-descuento));
        System.out.println("=======================================");
        System.out.println("             Hasta pronto!             ");
        System.out.println("=======================================");
    }
}
