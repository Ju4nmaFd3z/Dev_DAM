package tema_10.ejercicio_09;

import java.util.Arrays;
import java.util.List;

public class Carta implements Comparable<Carta> {
    protected static final String[] cartas = { "as", "2", "3", "4", "5", "6", "7", "sota", "caballo", "rey" };
    private static final List<String> LISTA_CARTAS = Arrays.asList(cartas);
    protected static final String[] palos = { "bastos", "copas", "espadas", "oros" };
    private static final List<String> LISTA_PALOS = Arrays.asList(palos);

    private final String carta;
    private final String palo;

    public Carta (String carta, String palo){
        this.carta = carta;
        this.palo = palo;
    }

    public String getCarta() {
        return carta;
    }

    public String getPalo() {
        return palo;
    }

    @Override
    public int compareTo(Carta o) {
        int indiceCartaThis = LISTA_CARTAS.indexOf(this.carta);
        int indiceCartaOther = LISTA_CARTAS.indexOf(o.getCarta());
        int indicePaloThis = LISTA_PALOS.indexOf(this.palo);
        int indicePaloOther = LISTA_PALOS.indexOf(o.getPalo());
        if (indicePaloThis != indicePaloOther) {
            return indicePaloThis - indicePaloOther;
        }
        return indiceCartaThis - indiceCartaOther;
    }

    @Override
    public String toString() {
        String string = "%s de %s.".formatted(carta, palo);
        return string;
    }
}
