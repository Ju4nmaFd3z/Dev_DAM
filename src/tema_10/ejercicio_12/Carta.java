package tema_10.ejercicio_12;

public class Carta {
    protected static final String[] cartas = { "as", "2", "3", "4", "5", "6", "7", "sota", "caballo", "rey" };
    protected static final String[] palos = { "bastos", "copas", "espadas", "oros" };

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
    public String toString() {
        String string = "%s de %s.".formatted(carta, palo);
        return string;
    }
}
