package model;

public class GuiaTuristico extends EntidadAgencia implements Registrable {

    private String especialidad;

    public GuiaTuristico(String codigo, String nombre, String especialidad) {
        super(codigo, nombre);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {
        return mostrarDatosBase()
                + " | Especialidad: "
                + especialidad;
    }
}
