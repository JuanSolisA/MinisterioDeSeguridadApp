import java.util.ArrayList;
import java.util.List;
// Clase Sucursal que hereda de Entidad
class Sucursal extends Entidad {
    private String codigoSucursal;
    private String domicilio;
    private int numEmpleados;
    private List<Vigilante> vigilantes;

    public Sucursal(String codigo, String domicilioCentral, String codigoSucursal, String domicilio, int numEmpleados) {
        super(codigo, domicilioCentral);
        this.codigoSucursal = codigoSucursal;
        this.domicilio = domicilio;
        this.numEmpleados = numEmpleados;
        this.vigilantes = new ArrayList<>();
    }

    // Getters y setters
    public String getCodigoSucursal() {
        return codigoSucursal;
    }

    public void setCodigoSucursal(String codigoSucursal) {
        this.codigoSucursal = codigoSucursal;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public int getNumEmpleados() {
        return numEmpleados;
    }

    public void setNumEmpleados(int numEmpleados) {
        this.numEmpleados = numEmpleados;
    }

    public List<Vigilante> getVigilantes() {
        return vigilantes;
    }

    public void setVigilantes(List<Vigilante> vigilantes) {
        this.vigilantes = vigilantes;
    }
}
