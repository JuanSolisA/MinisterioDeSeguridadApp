package seguridad.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

/** Usuario de un vigilante: queda vinculado al vigilante real para ver solo su información. */
@Entity
@DiscriminatorValue("VIGILANTE")
public class UsuarioVigilante extends Usuario {

    @ManyToOne
    private Vigilante vigilante;

    protected UsuarioVigilante() { }

    public UsuarioVigilante(String nombreUsuario, String password, Vigilante vigilante) {
        super(nombreUsuario, password);
        this.vigilante = vigilante;
    }

    public Vigilante getVigilante() { return vigilante; }

    @Override
    public Rol getRol() { return Rol.VIGILANTE; }
}
