package tema_10.ejercicio_06;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
        HashMap<String, String> usuarios = new HashMap<>();
        usuarios.put("ju4nma", "00000");
        usuarios.put("fulan1to", "12345");
        usuarios.put("meng4nito", "54321");

        int OPORTUNIDADES = 3;
        System.out.println("---ÁREA RESTRINGIDA---");
        System.out.println("·Introduzca Credenciales:");

        do {
            String user = System.console().readLine("Usuario: ");
            String passwd = System.console().readLine("Contraseña: ");
            if (usuarios.containsKey(user)&&usuarios.get(user).equals(passwd)) {
                System.out.println("Ha accedido al área restringida.");
                break;
            } else {
                System.out.println("Credenciales incorrectas, inténtalo de nuevo.");
                OPORTUNIDADES--;
            }
        } while (OPORTUNIDADES>0);

        if (OPORTUNIDADES == 0) {
            System.out.println("Lo siento, no tiene acceso al área restringida.");
        }
    }
}
