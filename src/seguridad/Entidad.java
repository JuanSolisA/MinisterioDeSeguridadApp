package seguridad;



import java.io.Serializable;
import java.util.ArrayList;

public class Entidad implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String domicilio;
    private ArrayList<Sucursal> sucursales;

    public Entidad(String codigo, String domicilio) {
        this.codigo = codigo;
        this.domicilio = domicilio;
        this.sucursales = new ArrayList<>();
    }

    public void agregarSucursal(Sucursal sucursal) {
        sucursales.add(sucursal);
    }

    public String getCodigo() {
        return codigo;
    }

    public ArrayList<Sucursal> getSucursales() {
        return sucursales;
    }

    @Override
    public String toString() {
        return "Entidad{" +
                "codigo='" + codigo + '\'' +
                ", domicilio='" + domicilio + '\'' +
                '}';
    }
}
