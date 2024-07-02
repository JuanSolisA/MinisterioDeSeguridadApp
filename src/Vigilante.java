
class Vigilante {

    private String codigo;
    private int edad;
    private String fechaContratacion;
    private boolean arma;

    public Vigilante(String codigo, int edad, String fechaContratacion, boolean arma) {
        this.codigo = codigo;
        this.edad = edad;
        this.fechaContratacion = fechaContratacion;
        this.arma = arma;
    }

    // Getters y setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(String fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public boolean isArma() {
        return arma;
    }

    public void setArma(boolean arma) {
        this.arma = arma;
    }
}
