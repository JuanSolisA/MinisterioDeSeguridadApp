package seguridad;



public class VigilanteUsuario extends Usuario {
    private static final long serialVersionUID = 1L;
    private Vigilante vigilante;

    public VigilanteUsuario(String usuario, String password, Vigilante vigilante) {
        super(usuario, password, "Vigilante");
        this.vigilante = vigilante;
    }

    @Override
    public void mostrarMenu(Sistema sistema) {
        EntradaSalida.mostrarMensaje("===== Menú Vigilante =====");
        EntradaSalida.mostrarMensaje("1. Ver información del vigilante");
        EntradaSalida.mostrarMensaje("2. Salir");
        EntradaSalida.mostrarMensaje("==============================");
        int opcion = EntradaSalida.leerInt("Seleccione una opción:");
        switch (opcion) {
            case 1:
                EntradaSalida.mostrarMensaje(vigilante.toString());
                break;
            case 2:
                return;
            default:
                EntradaSalida.mostrarMensaje("Opción no válida");
                break;
        }
    }
}
