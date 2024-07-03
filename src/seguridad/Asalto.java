package seguridad;



import java.io.Serializable;

public class Asalto implements Serializable {
    private static final long serialVersionUID = 1L;
    private PersonaDetenida persona;
    private String fecha;

    public Asalto(PersonaDetenida persona, String fecha) {
        this.persona = persona;
        this.fecha = fecha;
    }

    public PersonaDetenida getPersona() {
        return persona;
    }

    @Override
    public String toString() {
        return "Asalto{" +
                "persona=" + persona +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
