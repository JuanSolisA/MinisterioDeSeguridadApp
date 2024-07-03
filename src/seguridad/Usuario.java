package seguridad;



import java.io.Serializable;

public abstract class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String usuario;
    private String password;
    private String rol;

    public Usuario(String usuario, String password, String rol) {
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
    }

    public boolean coincidenUsrPwd(String usr, String pwd) {
        return this.usuario.equals(usr) && this.password.equals(pwd);
    }

    public abstract void mostrarMenu(Sistema sistema);

    @Override
    public String toString() {
        return "Usuario{" +
                "usuario='" + usuario + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}
