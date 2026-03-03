package tema_09.GestionUsuarios.usuarios;

public class UserManager implements Authentication {
    private final int MAX_USUARIOS = 100;
    Usuario[] lista = new Usuario[MAX_USUARIOS];
    int usuariosRegistrados = 0;
    Usuario[] loggedUsers = new Usuario[MAX_USUARIOS];
    int usuariosLogueados = 0;



    public UserManager() {

        this.usuariosRegistrados = 1;
        lista[0] = new Usuario("Juanma", "Fernández", "juanmafr2007@gmail.com", "1234");
        this.usuariosLogueados = 0;
    }


    private boolean existsUser(String correo) {
        for (int i = 0; i < usuariosRegistrados; i++) {
            if (lista[i].getCorreo().equals(correo)) {
                return true;
            }
        }
        return false;
    }

    private Usuario getUserByEmail(String correo) {
        for (int i = 0; i < usuariosRegistrados; i++) {
            if (lista[i].getCorreo().equals(correo)) {
                return lista[i];
            }
        }
        return null;
    }

    @Override
    public boolean login(String correo, String contraseña) throws UserNotRegistered{
        if(this.isLoggedIn(correo))
            return true;
        else if(!existsUser(correo)){
            throw new UserNotRegistered("El usuario con correo" + correo + " no está registrado.");
        } else {
            Usuario user = getUserByEmail(correo);
            if(user.getContraseña().equals(contraseña)){
                loggedUsers[usuariosLogueados++] = user;                
                return true;
            } else {
                return false;
            }
        }
    }

    @Override
    public boolean logout(String correo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'logout'");
    }

    @Override
    public boolean isLoggedIn(String correo) {
        for (int i = 0; i < usuariosLogueados; i++) {
            if (loggedUsers[i].getCorreo().equals(correo)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getCurrentUser() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCurrentUser'");
    }

    @Override
    public void register(String nombre, String apellidos, String correo, String contraseña) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'register'");
    }   

}