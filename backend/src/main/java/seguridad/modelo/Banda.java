package seguridad.modelo;

import jakarta.persistence.*;

/** Banda organizada: número de banda y número de miembros. */
@Entity
public class Banda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private int numero;

    private int cantidadMiembros;

    protected Banda() { }

    public Banda(int numero, int cantidadMiembros) {
        this.numero = numero;
        this.cantidadMiembros = cantidadMiembros;
    }

    public Long getId() { return id; }
    public int getNumero() { return numero; }
    public int getCantidadMiembros() { return cantidadMiembros; }

    /** Solo se puede cambiar la cantidad de miembros; el número identifica a la banda y no cambia. */
    public void setCantidadMiembros(int cantidadMiembros) { this.cantidadMiembros = cantidadMiembros; }
}
