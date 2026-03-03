package tema_10.ejercicio_07;

public class Coin {
    private String value;
    private String position;

    public Coin(String value, String position) {
        this.value = value;
        this.position = position;
    }

    public String getValue() {
        return value;
    }

    public String getPosition() {
        return position;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        String coin = ("%s - %s").formatted(value, position);
        return coin;
    }
}