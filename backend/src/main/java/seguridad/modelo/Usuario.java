package seguridad.modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

/**
 * Usuario del sistema (clase abstracta). Cada tipo de usuario es una subclase y
 * define sus permisos sobrescribiendo {@link #getRol()} (herencia + polimorfismo).
 * Todas las subclases se guardan en una sola tabla con una columna "tipo".
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo")
public abstract class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombreUsuario;

    /** Se guarda encriptada, nunca en texto plano. */
    @JsonIgnore
    @Column(nullable = false)
    private String password;

    protected Usuario() { }

    protected Usuario(String nombreUsuario, String password) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
    }

    /** Cada subclase dice qué rol tiene. */
    public abstract Rol getRol();

    public Long getId() { return id; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
