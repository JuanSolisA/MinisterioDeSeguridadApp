package seguridad.modelo;

import jakarta.persistence.*;

/** Juez: clave interna del juzgado, nombre y años de servicio. */
@Entity
public class Juez {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String claveInterna;

    @Column(nullable = false)
    private String nombre;

    private int aniosServicio;

    protected Juez() { }

    public Juez(String claveInterna, String nombre, int aniosServicio) {
        this.claveInterna = claveInterna;
        this.nombre = nombre;
        this.aniosServicio = aniosServicio;
    }

    public Long getId() { return id; }
    public String getClaveInterna() { return claveInterna; }
    public String getNombre() { return nombre; }
    public int getAniosServicio() { return aniosServicio; }
}
