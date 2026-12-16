package model;

/**
 * Representa a un guía turístico de la agencia.
 * Hereda los datos comunes de EntidadAgencia y agrega su especialidad.
 */

public class GuiaTuristico extends EntidadAgencia implements Registrable {

    private String especialidad;

    public GuiaTuristico(String codigo, String nombre, String especialidad) {
        super(codigo, nombre);
        setEspecialidad(especialidad);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }
        this.especialidad = especialidad.trim();
    }

    @Override
    public String mostrarResumen() {
        return mostrarDatosBase()
                + " | Especialidad: "
                + especialidad;
    }
}
