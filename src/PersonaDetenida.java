import java.util.ArrayList;
import java.util.List;
// Clase PersonaDetenida
class PersonaDetenida {
    private String clave;
    private String nombreCompleto;
    private List<Asalto> asaltos;

    public PersonaDetenida(String clave, String nombreCompleto) {
        this.clave = clave;
        this.nombreCompleto = nombreCompleto;
        this.asaltos = new ArrayList<>();
    }

    // Getters y setters
    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public List<Asalto> getAsaltos() {
        return asaltos;
    }

    public void setAsaltos(List<Asalto> asaltos) {
        this.asaltos = asaltos;
    }
}