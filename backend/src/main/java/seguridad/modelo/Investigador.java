package seguridad.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("INVESTIGADOR")
public class Investigador extends Usuario {

    protected Investigador() { }

    public Investigador(String nombreUsuario, String password) {
        super(nombreUsuario, password);
    }

    @Override
    public Rol getRol() { return Rol.INVESTIGADOR; }
}
