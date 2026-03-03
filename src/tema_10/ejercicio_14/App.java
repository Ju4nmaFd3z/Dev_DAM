package tema_10.ejercicio_14;

import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, Double> productos = new HashMap<>();
        productos.put("avena", 2.21);
        productos.put("garbanzos", 2.39);
        productos.put("tomates", 1.59);
        productos.put("jengibre", 3.13);
        productos.put("quinoa", 4.50);
        productos.put("guisantes", 1.60);
        ArrayList<String> carritoProductos = new ArrayList<>();
        ArrayList<Integer> carritoCantidades = new ArrayList<>();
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
            carritoProductos.add(productoIntroducido);
            carritoCantidades.add(cantidadIntroducida);
        } while (!productoIntroducido.equals("fin"));
        Double total = 0.0;
        System.out.println("=======================================");
        System.out.println("Producto   Precio   Cantidad   Subtotal");
        System.out.println("=======================================");
        for (int i=0; i<carritoProductos.size(); i++) {
            String clave = carritoProductos.get(i);
            String producto = clave.substring(0, 1).toUpperCase()+clave.substring(1);
            double precio = productos.get(clave);
            int cantidad = carritoCantidades.get(i);
            double subtotal = precio*cantidad;
            total += subtotal;
            System.out.printf("%-11s%-9.2f%-11d%-8.2f%n", producto, precio, cantidad, subtotal);
        }
        System.out.println("=======================================");
        System.out.println("TOTAL: "+total);
        System.out.println("=======================================");
        System.out.println("             Hasta pronto!             ");
        System.out.println("=======================================");
    }
}
