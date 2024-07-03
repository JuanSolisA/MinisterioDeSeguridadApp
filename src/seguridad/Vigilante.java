package seguridad;



import java.io.Serializable;

public class Vigilante implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private int edad;

    public Vigilante(String codigo, int edad) {
        this.codigo = codigo;
        this.edad = edad;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Vigilante{" +
                "codigo='" + codigo + '\'' +
                ", edad=" + edad +
                '}';
    }
}
