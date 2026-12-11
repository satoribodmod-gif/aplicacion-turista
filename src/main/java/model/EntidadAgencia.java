package model;

public abstract class EntidadAgencia {

    private String codigo;
    private String nombre;

    public EntidadAgencia(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected String mostrarDatosBase() {
        return "Código: " + codigo + " | nombre: " + nombre;
    }

}
