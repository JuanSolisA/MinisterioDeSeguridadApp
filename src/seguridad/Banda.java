package seguridad;



import java.io.Serializable;
import java.util.ArrayList;

public class Banda implements Serializable {
    private static final long serialVersionUID = 1L;
    private String numeroBanda;
    private int numeroMiembros;
    private ArrayList<PersonaDetenida> miembros;

    public Banda(String numeroBanda, int numeroMiembros) {
        this.numeroBanda = numeroBanda;
        this.numeroMiembros = numeroMiembros;
        this.miembros = new ArrayList<>();
    }

    public void agregarMiembro(PersonaDetenida persona) {
        miembros.add(persona);
    }

    public ArrayList<PersonaDetenida> obtenerMiembros() {
        return miembros;
    }

    public String getNumeroBanda() {
        return numeroBanda;
    }

    public int getNumeroMiembros() {
        return numeroMiembros;
    }

    @Override
    public String toString() {
        return "Banda: NumeroBanda:" + numeroBanda + ", NumeroMiembros:" + numeroMiembros;
    }
}
