package seguridad.modelo;

import jakarta.persistence.*;

/** Entidad bancaria/financiera: se identifica por un código y el domicilio de su Central. */
@Entity
public class Entidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String domicilioCentral;

    protected Entidad() { }

    public Entidad(String codigo, String domicilioCentral) {
        this.codigo = codigo;
        this.domicilioCentral = domicilioCentral;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDomicilioCentral() { return domicilioCentral; }
    public void setDomicilioCentral(String domicilioCentral) { this.domicilioCentral = domicilioCentral; }
}
