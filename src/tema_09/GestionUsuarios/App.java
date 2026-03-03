package tema_09.GestionUsuarios;

import tema_09.GestionUsuarios.usuarios.UserManager;
import tema_09.GestionUsuarios.usuarios.UserNotRegistered;

public class App {
    public static void main(String[] args) throws Exception {
        UserManager manager = new UserManager();
        int opcion = -1;
        do{
            System.out.println("1. Iniciar sesión");
            System.out.println("2. Salir");
            switch(opcion=Integer.parseInt(System.console().readLine())){
                case 1:
                    System.out.print("Correo: ");
                    String correo = System.console().readLine();
                    System.out.print("Contraseña: ");
                    String contraseña = System.console().readLine();
                    // Aquí iría la lógica para autenticar al usuario
                    System.out.println("Intentando iniciar sesión con " + correo);
                    try{
                        if(manager.login(correo, contraseña)){
                            System.out.println("Inicio de sesión exitoso.");
                        } else {
                            System.out.println("Error en el inicio de sesión. Credenciales incorrectas.");
                        }
                    } catch (UserNotRegistered e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                    break;
                default:
            }
        }while(opcion != 2);
        
    }
}