package tema_10.repaso.ejercicio_01;

public class Jugador implements Comparable<Jugador>{
    private final String id;
    private String nickname;
    private int puntuacion;

    public Jugador (String id, String nickname, int puntuacion) {
        this.id = id;
        this.nickname = nickname;
        this.puntuacion = puntuacion;
    }

    public Jugador (String id, String nickname) {
        this.id = id;
        this.nickname = nickname;
        this.puntuacion = 0;
    }

    public String getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public int compareTo(Jugador o) {
        return Integer.compare(o.puntuacion, this.puntuacion);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return obj instanceof Jugador otro && this.id.equals(otro.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        String string = """
                ID: %s
                NickName: %s
                Puntuación: %s
                """.formatted(id, nickname, puntuacion);
        return string;
    }
}
