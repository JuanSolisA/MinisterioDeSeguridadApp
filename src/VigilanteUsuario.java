class VigilanteUsuario extends Usuario {
    public VigilanteUsuario() {
        super("vigilante");
    }

    @Override
    public void consultarInformacion() {
        // Implementación para consultar información como vigilante
    }

    @Override
    public void administrarInformacion() {
        // No implementado para vigilante
    }
}
