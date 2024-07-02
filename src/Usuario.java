abstract class Usuario {
    protected String tipoUsuario;

    public Usuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public abstract void consultarInformacion();

    public abstract void administrarInformacion();
}