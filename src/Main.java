import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido al sistema de seguridad del Ministerio del Interior.");
        System.out.println("Ingrese su tipo de usuario (vigilante, investigador, administrador):");
        String tipoUsuario = scanner.nextLine();

        Usuario usuario;

        if (tipoUsuario.equalsIgnoreCase("vigilante")) {
            usuario = new VigilanteUsuario();
        } else if (tipoUsuario.equalsIgnoreCase("investigador")) {
            usuario = new InvestigadorUsuario();
        } else if (tipoUsuario.equalsIgnoreCase("administrador")) {
            usuario = new AdministradorUsuario();
        } else {
            System.out.println("Tipo de usuario no válido. Saliendo del sistema.");
            return;
        }

        System.out.println("¿Qué acción desea realizar? (consultar, administrar)");
        String accion = scanner.nextLine();

        if (accion.equalsIgnoreCase("consultar")) {
            usuario.consultarInformacion();
        } else if (accion.equalsIgnoreCase("administrar")) {
            usuario.administrarInformacion();
        } else {
            System.out.println("Acción no válida. Saliendo del sistema.");
            return;
        }

        scanner.close();
    }
}
