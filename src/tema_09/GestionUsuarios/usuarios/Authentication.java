package tema_09.GestionUsuarios.usuarios;

public interface Authentication {
    public boolean login(String correo, String contraseña) throws UserNotRegistered;

    public boolean logout(String correo);

    public boolean isLoggedIn(String correo);

    public String getCurrentUser();

    public void register(String nombre, String apellidos, String correo, String contraseña);
}