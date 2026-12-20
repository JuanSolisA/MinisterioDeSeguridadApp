import java.util.Scanner;

// Métodos de entrada y salida
public class EntradaSalida {

    // Este método muestra un mensaje en pantalla y lee un caracter
    public static char leerCaracter(String texto) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(texto);
        String st = scanner.nextLine();
        return (st == null || st.length() == 0 ? '0' : st.charAt(0));
    }

    // Este método lee un string
    public static String leerString(String texto) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(texto);
        String st = scanner.nextLine();
        return (st == null ? "" : st);
    }

    // Este método muestra un string
    public static void mostrarString(String s) {
        System.out.println(s);
    }

    // Este método muestra un texto y espera un s:sí o un n:no
    public static boolean leerBoolean(String texto) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(texto + " (s:Si, n:No)");
        String st = scanner.nextLine();
        return (st.charAt(0) == 's' || st.charAt(0) == 'S');
    }

}
