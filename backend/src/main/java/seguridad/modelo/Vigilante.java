package seguridad.modelo;

import jakarta.persistence.*;

/** Vigilante: se identifica por un código y su edad. Se contrata mediante {@link Contratacion}. */
@Entity
public class Vigilante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    private int edad;

    protected Vigilante() { }

    public Vigilante(String codigo, int edad) {
        this.codigo = codigo;
        this.edad = edad;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public int getEdad() { return edad; }
}
