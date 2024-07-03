package seguridad;



import java.io.Serializable;

public class PersonaDetenida implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String nombreCompleto;
    private Juez juez;
    private boolean condenado;
    private int tiempoCarcel;

    public PersonaDetenida(String codigo, String nombreCompleto) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
    }

    public void asignarJuez(Juez juez, boolean condenado, int tiempoCarcel) {
        this.juez = juez;
        this.condenado = condenado;
        this.tiempoCarcel = tiempoCarcel;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return "PersonaDetenida{" +
                "codigo='" + codigo + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", juez=" + juez +
                ", condenado=" + condenado +
                ", tiempoCarcel=" + tiempoCarcel +
                '}';
    }
}
