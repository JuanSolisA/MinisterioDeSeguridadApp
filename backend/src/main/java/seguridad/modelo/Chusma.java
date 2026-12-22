package seguridad.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CHUSMA")
public class Chusma extends Usuario {

    protected Chusma() { }

    public Chusma(String nombreUsuario, String password) {
        super(nombreUsuario, password);
    }

    @Override
    public Rol getRol() { return Rol.CHUSMA; }
}

