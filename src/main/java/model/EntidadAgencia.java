package model;

/**
 * Clase base para las entidades que participan en la agencia turística.
 * Reúne los datos que comparten: código y nombre.
 */

public abstract class EntidadAgencia {

    private String codigo;
    private String nombre;

    public EntidadAgencia(String codigo, String nombre) {
        setCodigo(codigo);
        setNombre(nombre);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    protected String mostrarDatosBase() {
        return "Código: " + codigo + " | nombre: " + nombre;
    }

    @Override
    public String toString() {
        return mostrarDatosBase();
    }

}
