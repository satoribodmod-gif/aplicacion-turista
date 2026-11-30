package model;

public class ServicioTuristico {

    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "Nombre: "
                + nombre
                + " | Duración: "
                + duracionHoras
                + " horas";
    }
}
