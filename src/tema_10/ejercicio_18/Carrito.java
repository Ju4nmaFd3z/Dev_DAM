package tema_10.ejercicio_18;

import java.util.ArrayList;

public class Carrito {
    private ArrayList<Elemento> carrito = new ArrayList<>();
    public void agrega(Elemento elemento) {
        boolean repetido = false;
        for (Elemento e : carrito) {
            if (elemento.getNombre().equals(e.getNombre())) {
                e.setCantidad(e.getCantidad()+elemento.getCantidad());
                repetido = true;
            }
        }
        if (!repetido) {
            carrito.add(elemento);
        }
    }
    public int numeroDeElementos() {
        return carrito.size();
    }
    public double importeTotal() {
        double total = 0.0;
        for (Elemento elemento : carrito) {
            total+=(elemento.getPrecio()*elemento.getCantidad());
        }
        return total;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=====================\n");
        sb.append("Contenido del carrito\n");
        sb.append("=====================\n");
        for (Elemento elemento : carrito) {
            sb.append(String.format("%s - PVP: %.2f  - Unidades: %d - Subtotal: %.2f%n",
            elemento.getNombre(), elemento.getPrecio(), elemento.getCantidad(), elemento.getSubtotal()));
        }
        sb.append("=====================\n");
        return sb.toString();
    }
}
