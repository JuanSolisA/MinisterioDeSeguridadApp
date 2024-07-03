package seguridad;



import java.io.Serializable;
import java.util.ArrayList;

public class Sucursal implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String domicilio;
    private int numEmpleados;
    private ArrayList<Vigilante> vigilantes;
    private ArrayList<Asalto> asaltos;

    public Sucursal(String codigo, String domicilio, int numEmpleados) {
        this.codigo = codigo;
        this.domicilio = domicilio;
        this.numEmpleados = numEmpleados;
        this.vigilantes = new ArrayList<>();
        this.asaltos = new ArrayList<>();
    }

    public void contratarVigilante(Vigilante vigilante, String fecha, boolean conArma) {
        vigilantes.add(vigilante);
    }

    public void registrarAsalto(PersonaDetenida persona, String fecha) {
        asaltos.add(new Asalto(persona, fecha));
    }

    public String getCodigo() {
        return codigo;
    }

    public ArrayList<Asalto> getAsaltos() {
        return asaltos;
    }

    @Override
    public String toString() {
        return "Sucursal{" +
                "codigo='" + codigo + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", numEmpleados=" + numEmpleados +
                '}';
    }
}
