package model;

public class Vehiculo extends EntidadAgencia implements Registrable {

    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String codigo, String nombre, String patente, int capacidadPasajeros) {
        super(codigo, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return mostrarDatosBase()
                + " | Patente: " + patente
                + " | Capacidad: " + capacidadPasajeros
                + " pasajeros";
    }

}
