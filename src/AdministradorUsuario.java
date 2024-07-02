// Clase AdministradorUsuario
class AdministradorUsuario extends Usuario {
    public AdministradorUsuario() {
        super("administrador");
    }

    @Override
    public void consultarInformacion() {
        // Implementación para consultar toda la información como administrador
    }

    @Override
    public void administrarInformacion() {
        // Implementación para administrar toda la información como administrador
    }
}