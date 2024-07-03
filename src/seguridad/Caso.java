package seguridad;



import java.io.Serializable;

public class Caso implements Serializable {
    private static final long serialVersionUID = 1L;
    private PersonaDetenida persona;
    private Juez juez;
    private boolean condenado;
    private int tiempoCarcel;

    public Caso(PersonaDetenida persona, Juez juez, boolean condenado, int tiempoCarcel) {
        this.persona = persona;
        this.juez = juez;
        this.condenado = condenado;
        this.tiempoCarcel = tiempoCarcel;
    }

    public PersonaDetenida getPersona() {
        return persona;
    }

    public Juez getJuez() {
        return juez;
    }

    public boolean isCondenado() {
        return condenado;
    }

    public int getTiempoCarcel() {
        return tiempoCarcel;
    }

    @Override
    public String toString() {
        return "Caso: Persona:" + persona.getCodigo() + ", Juez:" + juez.getClaveInterna() + ", Condenado:" + condenado + ", TiempoCarcel:" + tiempoCarcel;
    }
}
