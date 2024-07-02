import java.util.ArrayList;
import java.util.List;
// Clase Asalto
class Asalto {
    private String fecha;
    private Sucursal sucursalAsaltada;
    private PersonaDetenida personaDetenida;
    private List<Vigilante> vigilantesInvolucrados;

    public Asalto(String fecha, Sucursal sucursalAsaltada, PersonaDetenida personaDetenida) {
        this.fecha = fecha;
        this.sucursalAsaltada = sucursalAsaltada;
        this.personaDetenida = personaDetenida;
        this.vigilantesInvolucrados = new ArrayList<>();
    }

    // Getters y setters
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Sucursal getSucursalAsaltada() {
        return sucursalAsaltada;
    }

    public void setSucursalAsaltada(Sucursal sucursalAsaltada) {
        this.sucursalAsaltada = sucursalAsaltada;
    }

    public PersonaDetenida getPersonaDetenida() {
        return personaDetenida;
    }

    public void setPersonaDetenida(PersonaDetenida personaDetenida) {
        this.personaDetenida = personaDetenida;
    }

    public List<Vigilante> getVigilantesInvolucrados() {
        return vigilantesInvolucrados;
    }

    public void setVigilantesInvolucrados(List<Vigilante> vigilantesInvolucrados) {
        this.vigilantesInvolucrados = vigilantesInvolucrados;
    }
}