import java.util.ArrayList;
import java.util.List;

class Juez {
    private String claveJuzgado;
    private String nombre;
    private int añosServicio;
    private List<Asalto> casosJuzgados;

    public Juez(String claveJuzgado, String nombre, int añosServicio) {
        this.claveJuzgado = claveJuzgado;
        this.nombre = nombre;
        this.añosServicio = añosServicio;
        this.casosJuzgados = new ArrayList<>();
    }

    // Getters y setters
    public String getClaveJuzgado() {
        return claveJuzgado;
    }

    public void setClaveJuzgado(String claveJuzgado) {
        this.claveJuzgado = claveJuzgado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAñosServicio() {
        return añosServicio;
    }

    public void setAñosServicio(int añosServicio) {
        this.añosServicio = añosServicio;
    }

    public List<Asalto> getCasosJuzgados() {
        return casosJuzgados;
    }

    public void setCasosJuzgados(List<Asalto> casosJuzgados) {
        this.casosJuzgados = casosJuzgados;
    }
}