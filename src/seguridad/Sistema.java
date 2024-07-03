package seguridad;



import java.io.*;
import java.util.ArrayList;

public class Sistema implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Entidad> entidades;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Juez> jueces;

    public Sistema() {
        this.entidades = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.jueces = new ArrayList<>();
    }

    public static Sistema deserializar(String archivo) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(archivo);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (Sistema) ois.readObject();
        }
    }

    public void serializar(String archivo) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(archivo);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(this);
        }
    }

    public void arrancar() {
        Usuario usuario;
        String usr;
        String pwd;

        if (usuarios.isEmpty()) {
            EntradaSalida.mostrarMensaje("Primer arranque detectado. El primer usuario será el administrador.");
            usr = EntradaSalida.leerCadena("Ingrese su usuario:");
            pwd = EntradaSalida.leerCadena("Ingrese su password:");
            usuario = new AdministradorUsuario(usr, pwd);
            agregarUsuario(usuario);
            EntradaSalida.mostrarMensaje("Usuario administrador creado.");
        } else {
            do {
                usr = EntradaSalida.leerCadena("Ingrese su usuario:");
                pwd = EntradaSalida.leerCadena("Ingrese su password:");
                usuario = buscarUsuario(usr, pwd);
                if (usuario == null) {
                    EntradaSalida.mostrarMensaje("Usuario o contraseña incorrecta. Intente nuevamente.");
                }
            } while (usuario == null);
        }

        boolean continuar = true;
        while (continuar) {
            usuario.mostrarMenu(this);
            continuar = EntradaSalida.leerBoolean("¿Desea continuar en el sistema?");
        }
    }

    private Usuario buscarUsuario(String usr, String pwd) {
        for (Usuario usuario : usuarios) {
            if (usuario.coincidenUsrPwd(usr, pwd)) {
                return usuario;
            }
        }
        return null;
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarEntidad(Entidad entidad) {
        entidades.add(entidad);
    }

    public void agregarJuez(Juez juez) {
        jueces.add(juez);
    }

    public ArrayList<Entidad> getEntidades() {
        return entidades;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Juez> getJueces() {
        return jueces;
    }

    public static void main(String[] args) {
        Sistema sistema;
        try {
            sistema = Sistema.deserializar("sistema.txt");
            EntradaSalida.mostrarMensaje("Datos cargados desde el archivo.");
        } catch (IOException | ClassNotFoundException e) {
            sistema = new Sistema();
            EntradaSalida.mostrarMensaje("Sistema inicializado sin datos.");
        }

        sistema.arrancar();

        try {
            sistema.serializar("sistema.txt");
            EntradaSalida.mostrarMensaje("Datos guardados en el archivo.");
        } catch (IOException e) {
            EntradaSalida.mostrarMensaje("Error al guardar el sistema: " + e.getMessage());
        }
    }
}
