import java.util.ArrayList;
import java.util.List;

// Clase Banda
class Banda {
    private int numero;
    private int numMiembros;
    private List<PersonaDetenida> personasIntegradas;

    public Banda(int numero, int numMiembros) {
        this.numero = numero;
        this.numMiembros = numMiembros;
        this.personasIntegradas = new ArrayList<>();
    }

    // Getters y setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getNumMiembros() {
        return numMiembros;
    }

    public void setNumMiembros(int numMiembros) {
        this.numMiembros = numMiembros;
    }

    public List<PersonaDetenida> getPersonasIntegradas() {
        return personasIntegradas;
    }

    public void setPersonasIntegradas(List<PersonaDetenida> personasIntegradas) {
        this.personasIntegradas = personasIntegradas;
    }
}