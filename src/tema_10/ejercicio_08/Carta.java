package tema_10.ejercicio_08;

public class Carta {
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
