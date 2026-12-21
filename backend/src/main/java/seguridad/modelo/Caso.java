package seguridad.modelo;

import jakarta.persistence.*;

/**
 * Caso judicial de un delito (asalto): qué juez lo llevó, si hubo condena y cuántos meses de cárcel.
 * Como cada asalto tiene su caso, una misma persona puede ser juzgada por jueces distintos.
 */
@Entity
public class Caso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(unique = true)
    private Asalto asalto;

    @ManyToOne(optional = false)
    private Juez juez;

    private boolean condenado;

    /** Meses de condena; 0 si no fue condenado. */
    private int mesesCondena;
    
    protected Caso() { }

    public Caso(Asalto asalto, Juez juez, boolean condenado, int mesesCondena) {
        this.asalto = asalto;
        this.juez = juez;
        this.condenado = condenado;
        this.mesesCondena = condenado ? mesesCondena : 0;
    }

    public Long getId() { return id; }
    public Asalto getAsalto() { return asalto; }
    public Juez getJuez() { return juez; }
    public boolean isCondenado() { return condenado; }
    public int getMesesCondena() { return mesesCondena; }
    
    public void actualizar(Juez juez, boolean condenado, int mesesCondena){
        this.juez = juez;
        this.condenado = condenado;
        if (condenado) {
            this.mesesCondena=mesesCondena;
        } else {
            this.mesesCondena=0;
        }
    }
}
