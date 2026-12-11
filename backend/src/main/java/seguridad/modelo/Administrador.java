package seguridad.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMINISTRADOR")
public class Administrador extends Usuario {

    protected Administrador() { }

    public Administrador(String nombreUsuario, String password) {
        super(nombreUsuario, password);
    }

    @Override
    public Rol getRol() { return Rol.ADMINISTRADOR; }
}
