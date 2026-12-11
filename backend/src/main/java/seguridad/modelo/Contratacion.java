package seguridad.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Relación Vigilante - Sucursal con sus propios datos (fecha y si fue con arma).
 * Un vigilante puede tener muchas contrataciones en distintas sucursales y fechas.
 */
@Entity
public class Contratacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Vigilante vigilante;

    @ManyToOne(optional = false)
    private Sucursal sucursal;

    @Column(nullable = false)
    private LocalDate fecha;

    private boolean conArma;

    protected Contratacion() { }

    public Contratacion(Vigilante vigilante, Sucursal sucursal, LocalDate fecha, boolean conArma) {
        this.vigilante = vigilante;
        this.sucursal = sucursal;
        this.fecha = fecha;
        this.conArma = conArma;
    }

    public Long getId() { return id; }
    public Vigilante getVigilante() { return vigilante; }
    public Sucursal getSucursal() { return sucursal; }
    public LocalDate getFecha() { return fecha; }
    public boolean isConArma() { return conArma; }
}
