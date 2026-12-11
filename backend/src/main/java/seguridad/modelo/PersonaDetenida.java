package seguridad.modelo;

import jakarta.persistence.*;

/** Persona detenida por asaltar sucursales. Puede pertenecer (o no) a una banda. */
@Entity
public class PersonaDetenida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombreCompleto;

    /** null si no pertenece a ninguna banda. */
    @ManyToOne
    private Banda banda;

    protected PersonaDetenida() { }

    public PersonaDetenida(String codigo, String nombreCompleto, Banda banda) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
        this.banda = banda;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombreCompleto() { return nombreCompleto; }
    public Banda getBanda() { return banda; }
    public void setBanda(Banda banda) { this.banda = banda; }
}
