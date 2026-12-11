package model;

public abstract class ServicioTuristico {

    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public String mostrarInformacion() {
        return "Nombre: "
                + nombre
                + " | Duración: "
                + duracionHoras
                + " horas";
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }
}
