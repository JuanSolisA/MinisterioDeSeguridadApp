package seguridad.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Relación Persona - Sucursal con fecha: una persona asalta una sucursal en una fecha.
 * Cada asalto es un delito que puede tener su propio {@link Caso} judicial.
 */
@Entity
public class Asalto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private PersonaDetenida persona;

    @ManyToOne(optional = false)
    private Sucursal sucursal;

    @Column(nullable = false)
    private LocalDate fecha;

    protected Asalto() { }

    public Asalto(PersonaDetenida persona, Sucursal sucursal, LocalDate fecha) {
        this.persona = persona;
        this.sucursal = sucursal;
        this.fecha = fecha;
    }

    public Long getId() { return id; }
    public PersonaDetenida getPersona() { return persona; }
    public Sucursal getSucursal() { return sucursal; }
    public LocalDate getFecha() { return fecha; }
}
