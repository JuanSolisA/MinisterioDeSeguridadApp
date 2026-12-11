package seguridad.modelo;

import jakarta.persistence.*;

/** Sucursal de una entidad. Muchas sucursales pertenecen a una entidad (ManyToOne). */
@Entity
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String domicilio;

    private int cantidadEmpleados;

    @ManyToOne(optional = false)
    private Entidad entidad;

    protected Sucursal() { }

    public Sucursal(String codigo, String domicilio, int cantidadEmpleados, Entidad entidad) {
        this.codigo = codigo;
        this.domicilio = domicilio;
        this.cantidadEmpleados = cantidadEmpleados;
        this.entidad = entidad;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDomicilio() { return domicilio; }
    public int getCantidadEmpleados() { return cantidadEmpleados; }
    public Entidad getEntidad() { return entidad; }
}
