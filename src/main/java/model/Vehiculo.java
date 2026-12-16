package model;

/**
 * Representa un vehículo disponible para los servicios turísticos.
 * Guarda su patente y la cantidad máxima de pasajeros.
 */

public class Vehiculo extends EntidadAgencia implements Registrable {

    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String codigo, String nombre, String patente, int capacidadPasajeros) {
        super(codigo, nombre);
        setPatente(patente);
        setCapacidadPasajeros(capacidadPasajeros);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {

        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }
        this.patente = patente.trim();
    }

    public int getCapacidadPasajeros() {

        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {

        if (capacidadPasajeros <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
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
