package seguridad;



import java.io.Serializable;

public class Juez implements Serializable {
    private static final long serialVersionUID = 1L;
    private String claveInterna;
    private String nombre;
    private int añosServicio;

    public Juez(String claveInterna, String nombre, int añosServicio) {
        this.claveInterna = claveInterna;
        this.nombre = nombre;
        this.añosServicio = añosServicio;
    }

    public String getClaveInterna() {
        return claveInterna;
    }

    @Override
    public String toString() {
        return "Juez{" +
                "claveInterna='" + claveInterna + '\'' +
                ", nombre='" + nombre + '\'' +
                ", añosServicio=" + añosServicio +
                '}';
    }
}
